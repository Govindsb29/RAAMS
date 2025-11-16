package com.restaurant.orderservice.service;

import com.restaurant.orderservice.dto.BillingRequestDTO;
import com.restaurant.orderservice.dto.BillingResponseDTO;
import com.restaurant.orderservice.entity.Order;
import com.restaurant.orderservice.entity.OrderItem;
import com.restaurant.orderservice.entity.RestaurantData;
import com.restaurant.orderservice.enums.OrderStatus;
import com.restaurant.orderservice.exception.OrderNotFoundException;
import com.restaurant.orderservice.exception.RestaurantDataNotFoundException;
import com.restaurant.orderservice.repository.OrderItemRepository;
import com.restaurant.orderservice.repository.OrderRepository;
import com.restaurant.orderservice.repository.RestaurantDataRepository;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BillingServiceImpl implements BillingService {
    private static final Logger logger = LoggerFactory.getLogger(BillingServiceImpl.class);
    private static final String BILLS_DIRECTORY = "bills/";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MMM dd, yyyy");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final RestaurantDataRepository restaurantDataRepository;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public BillingServiceImpl(OrderRepository orderRepository, OrderItemRepository orderItemRepository, RestaurantDataRepository restaurantDataRepository, JdbcTemplate jdbcTemplate) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.restaurantDataRepository = restaurantDataRepository;
        this.jdbcTemplate = jdbcTemplate;
        File directory = new File("bills/");
        if (!directory.exists()) {
            directory.mkdirs();
        }

    }

    public BillingResponseDTO generateBillAndUpdateStatus(BillingRequestDTO requestDTO) {
        logger.info("Generating bill for order ID: {} with status: {}", requestDTO.getOrderId(), requestDTO.getStatus());
        if (!requestDTO.getStatus().equalsIgnoreCase("COMPLETED") && !requestDTO.getStatus().equalsIgnoreCase("CANCELLED")) {
            throw new IllegalArgumentException("Status must be either 'COMPLETED' or 'CANCELLED'");
        } else {
            Order order = (Order)this.orderRepository.findById(requestDTO.getOrderId()).orElseThrow(() -> new OrderNotFoundException("Order not found with ID: " + requestDTO.getOrderId()));
            List<OrderItem> orderItems = this.orderItemRepository.findByOrderId(requestDTO.getOrderId());
            if (orderItems.isEmpty()) {
                throw new OrderNotFoundException("No items found for order ID: " + requestDTO.getOrderId());
            } else {
                RestaurantData restaurant = (RestaurantData)this.restaurantDataRepository.findFirstRestaurant().orElseThrow(() -> new RestaurantDataNotFoundException("Restaurant data not found"));
                String fileName = this.generateBillPDF(order, orderItems, restaurant, requestDTO.getStatus(), requestDTO.getPaymentMode());
                order.setStatus(OrderStatus.valueOf(requestDTO.getStatus().toUpperCase()));
                this.orderRepository.save(order);
                if (order.getTableNumber() != null) {
                    this.updateTableOccupiedStatus(order.getTableNumber(), false);
                } else {
                    logger.warn("Order {} does not have a table number assigned", order.getId());
                }

                logger.info("Bill generated successfully: {}", fileName);
                return new BillingResponseDTO(order.getId(), order.getStatus(), "Bill generated successfully and table marked as available", fileName);
            }
        }
    }

    private void updateTableOccupiedStatus(Integer tableNumber, boolean occupied) {
        String sql = "UPDATE restaurant_tables SET occupied = ? WHERE table_number = ?";
        int updated = this.jdbcTemplate.update(sql, new Object[]{occupied, tableNumber});
        if (updated > 0) {
            logger.info("Updated 'occupied' status of table {} to {}", tableNumber, occupied);
        } else {
            logger.warn("No table found with table_number {} to update occupancy", tableNumber);
        }

    }

    private void printCentered(PDPageContentStream contentStream, PDType1Font font, int fontSize, float pageWidth, float yPosition, String text) throws IOException {
        float textWidth = font.getStringWidth(text) / 1000.0F * (float)fontSize;
        float startX = (pageWidth - textWidth) / 2.0F;
        contentStream.beginText();
        contentStream.setFont(font, (float)fontSize);
        contentStream.newLineAtOffset(startX, yPosition);
        contentStream.showText(text);
        contentStream.endText();
    }

    private List<String> wrapText(String text, PDType1Font font, int fontSize, float maxWidth) throws IOException {
        List<String> lines = new ArrayList();
        String[] words = text.split(" ");
        StringBuilder currentLine = new StringBuilder();

        for(String word : words) {
            String testLine = currentLine.length() == 0 ? word : String.valueOf(currentLine) + " " + word;
            float testWidth = font.getStringWidth(testLine) / 1000.0F * (float)fontSize;
            if (testWidth > maxWidth) {
                if (currentLine.length() > 0) {
                    lines.add(currentLine.toString());
                    currentLine = new StringBuilder(word);
                } else {
                    lines.add(word);
                }
            } else {
                currentLine = new StringBuilder(testLine);
            }
        }

        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }

        return lines;
    }

    private String generateBillPDF(Order order, List<OrderItem> orderItems, RestaurantData restaurant, String status, String paymentMode) {
        Long var10000 = order.getId();
        String fileName = "bill_" + var10000 + "_" + System.currentTimeMillis() + ".pdf";
        String filePath = "bills/" + fileName;

        try (PDDocument document = new PDDocument()) {
            PDRectangle pageSize = new PDRectangle(227.0F, 700.0F);
            PDPage page = new PDPage(pageSize);
            document.addPage(page);
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            PDType1Font font = new PDType1Font(FontName.COURIER);
            PDType1Font boldFont = new PDType1Font(FontName.COURIER_BOLD);
            float margin = 10.0F;
            float yPosition = page.getMediaBox().getHeight() - margin - 20.0F;
            float pageWidth = page.getMediaBox().getWidth();
            int fontSize = 8;
            float leading = 12.0F;
            this.printCentered(contentStream, boldFont, fontSize, pageWidth, yPosition, "WELCOME!!!");
            yPosition -= leading;
            this.printCentered(contentStream, boldFont, fontSize, pageWidth, yPosition, restaurant.getName().toUpperCase());
            yPosition -= leading;
            String var10006 = restaurant.getAddress();
            this.printCentered(contentStream, font, fontSize, pageWidth, yPosition, var10006 + " " + restaurant.getCity());
            yPosition -= leading;
            this.printCentered(contentStream, font, fontSize, pageWidth, yPosition, "Original Receipt");
            yPosition = (float)((double)yPosition - (double)leading * (double)1.5F);
            contentStream.beginText();
            contentStream.setFont(font, (float)fontSize);
            contentStream.newLineAtOffset(margin, yPosition);
            LocalDateTime var10001 = order.getCreatedAt();
            contentStream.showText("Date: " + var10001.format(DATE_FORMATTER));
            contentStream.endText();
            LocalDateTime var68 = order.getCreatedAt();
            String timeText = "Time: " + var68.format(TIME_FORMATTER);
            float timeWidth = font.getStringWidth(timeText) / 1000.0F * (float)fontSize;
            contentStream.beginText();
            contentStream.setFont(font, (float)fontSize);
            contentStream.newLineAtOffset(pageWidth - margin - timeWidth, yPosition);
            contentStream.showText(timeText);
            contentStream.endText();
            yPosition -= leading;
            contentStream.beginText();
            contentStream.setFont(font, (float)fontSize);
            contentStream.newLineAtOffset(margin, yPosition);
            String var69 = order.getCustomerId() != null ? "Customer " + order.getCustomerId() : "Guest";
            contentStream.showText("Customer Name: " + var69);
            contentStream.endText();
            yPosition -= leading;
            contentStream.beginText();
            contentStream.setFont(font, (float)fontSize);
            contentStream.newLineAtOffset(margin, yPosition);
            Object var70 = order.getTableNumber() != null ? order.getTableNumber() : "N/A";
            contentStream.showText("Table: " + String.valueOf(var70));
            contentStream.endText();
            yPosition -= leading;
            contentStream.beginText();
            contentStream.setFont(font, (float)fontSize);
            contentStream.newLineAtOffset(margin, yPosition);
            contentStream.showText("Receipt No.: " + order.getId());
            contentStream.endText();
            yPosition = (float)((double)yPosition - (double)leading * (double)1.5F);
            String headerFmt = "%-19s %4s %7s %8s";
            String headerText = String.format(headerFmt, "Description", "Qty", "Price", "Total");
            contentStream.beginText();
            contentStream.setFont(boldFont, (float)fontSize);
            contentStream.newLineAtOffset(margin, yPosition);
            contentStream.showText(headerText);
            contentStream.endText();
            yPosition -= leading;

            for(OrderItem item : orderItems) {
                List<String> itemLines = this.wrapText(item.getItemName(), font, fontSize, 90.0F);
                String qtyText = String.format("%d", item.getQuantity());
                BigDecimal unitPrice = item.getAmount().divide(new BigDecimal(item.getQuantity()), 2, 4);
                String priceText = String.format("%.2f", unitPrice);
                String totalText = String.format("%.2f", item.getAmount());
                String row = String.format(headerFmt, itemLines.get(0), qtyText, priceText, totalText);
                contentStream.beginText();
                contentStream.setFont(font, (float)fontSize);
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText(row);
                contentStream.endText();
                yPosition -= leading;

                for(int i = 1; i < itemLines.size(); ++i) {
                    contentStream.beginText();
                    contentStream.setFont(font, (float)fontSize);
                    contentStream.newLineAtOffset(margin, yPosition);
                    contentStream.showText((String)itemLines.get(i));
                    contentStream.endText();
                    yPosition -= leading;
                }
            }

            yPosition = (float)((double)yPosition - (double)leading * (double)0.5F);
            String subTotalText = String.format("Sub Total: %.2f", order.getItemsTotalAmount());
            float subTotalWidth = font.getStringWidth(subTotalText) / 1000.0F * (float)fontSize;
            contentStream.beginText();
            contentStream.setFont(font, (float)fontSize);
            contentStream.newLineAtOffset(pageWidth - margin - subTotalWidth, yPosition);
            contentStream.showText(subTotalText);
            contentStream.endText();
            yPosition -= leading;
            if (order.getCgstAmount() != null && order.getCgstAmount().compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal cgstPercent = order.getCgstAmount().multiply(new BigDecimal(100)).divide(order.getItemsTotalAmount(), 0, 4);
                String cgstText = String.format("CGST: %d%% %.2f", cgstPercent.intValue(), order.getCgstAmount());
                float cgstWidth = font.getStringWidth(cgstText) / 1000.0F * (float)fontSize;
                contentStream.beginText();
                contentStream.setFont(font, (float)fontSize);
                contentStream.newLineAtOffset(pageWidth - margin - cgstWidth, yPosition);
                contentStream.showText(cgstText);
                contentStream.endText();
                yPosition -= leading;
            }

            if (order.getSgstAmount() != null && order.getSgstAmount().compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal sgstPercent = order.getSgstAmount().multiply(new BigDecimal(100)).divide(order.getItemsTotalAmount(), 0, 4);
                String sgstText = String.format("SGST: %d%% %.2f", sgstPercent.intValue(), order.getSgstAmount());
                float sgstWidth = font.getStringWidth(sgstText) / 1000.0F * (float)fontSize;
                contentStream.beginText();
                contentStream.setFont(font, (float)fontSize);
                contentStream.newLineAtOffset(pageWidth - margin - sgstWidth, yPosition);
                contentStream.showText(sgstText);
                contentStream.endText();
                yPosition -= leading;
            }

            if (order.getServiceTaxAmount() != null && order.getServiceTaxAmount().compareTo(BigDecimal.ZERO) > 0) {
                String serviceTaxText = String.format("Service Charge: %.2f", order.getServiceTaxAmount());
                float serviceTaxWidth = font.getStringWidth(serviceTaxText) / 1000.0F * (float)fontSize;
                contentStream.beginText();
                contentStream.setFont(font, (float)fontSize);
                contentStream.newLineAtOffset(pageWidth - margin - serviceTaxWidth, yPosition);
                contentStream.showText(serviceTaxText);
                contentStream.endText();
                yPosition -= leading;
            }

            String totalText = String.format("Total: %.2f", order.getTotalAmount());
            float totalWidth = boldFont.getStringWidth(totalText) / 1000.0F * (float)fontSize;
            contentStream.beginText();
            contentStream.setFont(boldFont, (float)fontSize);
            contentStream.newLineAtOffset(pageWidth - margin - totalWidth, yPosition);
            contentStream.showText(totalText);
            contentStream.endText();
            yPosition = (float)((double)yPosition - (double)leading * (double)1.5F);
            String pmLabel = "PAYMENT MODE: ";
            String pmValue = paymentMode != null ? paymentMode.toUpperCase() : status.toUpperCase();
            float pmLabelWidth = font.getStringWidth(pmLabel) / 1000.0F * (float)fontSize;
            contentStream.beginText();
            contentStream.setFont(font, (float)fontSize);
            contentStream.newLineAtOffset(margin, yPosition);
            contentStream.showText(pmLabel);
            contentStream.endText();
            contentStream.beginText();
            contentStream.setFont(boldFont, (float)fontSize);
            contentStream.newLineAtOffset(margin + pmLabelWidth, yPosition);
            contentStream.showText(pmValue);
            contentStream.endText();
            yPosition -= leading * 2.0F;
            this.printCentered(contentStream, font, fontSize, pageWidth, yPosition, "LESS PAPER, MORE TREES !!");
            yPosition -= leading;
            this.printCentered(contentStream, font, fontSize, pageWidth, yPosition, "THANK YOU FOR A DELICIOUS MEAL,");
            yPosition -= leading;
            String phone = restaurant.getPhone() != null ? restaurant.getPhone() : "1800 000000";
            this.printCentered(contentStream, font, fontSize, pageWidth, yPosition, "YOU CAN NOW CALL US ON " + phone);
            yPosition -= leading;
            this.printCentered(contentStream, font, fontSize, pageWidth, yPosition, "(TOLL-FREE) FOR QUERIES/COMPLAINTS.");
            contentStream.close();
            document.save(filePath);
            logger.info("PDF generated successfully: {}", filePath);
            return fileName;
        } catch (IOException e) {
            logger.error("Error generating PDF: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to generate PDF bill", e);
        }
    }

    public Resource downloadBill(String fileName) {
        try {
            Path filePath = Paths.get("bills/").resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            if (resource.exists()) {
                return resource;
            } else {
                throw new RuntimeException("File not found: " + fileName);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error downloading file: " + fileName, e);
        }
    }
}
