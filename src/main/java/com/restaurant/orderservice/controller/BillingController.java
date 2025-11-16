package com.restaurant.orderservice.controller;

import com.restaurant.orderservice.dto.BillingRequestDTO;
import com.restaurant.orderservice.dto.BillingResponseDTO;
import com.restaurant.orderservice.service.BillingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/billing"})
@Tag(
        name = "Billing",
        description = "API for generating bills and updating order status"
)
public class BillingController {
    private static final Logger logger = LoggerFactory.getLogger(BillingController.class);
    private final BillingService billingService;

    @Autowired
    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @PostMapping({"/generate"})
    @Operation(
            summary = "Generate bill and update order status",
            description = "Generate a PDF bill for an order and update its status to COMPLETED or CANCELLED"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "Bill generated successfully"
    ), @ApiResponse(
            responseCode = "400",
            description = "Invalid input"
    ), @ApiResponse(
            responseCode = "404",
            description = "Order not found"
    )})
    public ResponseEntity<BillingResponseDTO> generateBill(@RequestBody @Valid BillingRequestDTO requestDTO) {
        logger.info("Received request to generate bill for order: {}", requestDTO.getOrderId());
        BillingResponseDTO response = this.billingService.generateBillAndUpdateStatus(requestDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping({"/download/{fileName}"})
    @Operation(
            summary = "Download bill PDF",
            description = "Download a generated bill PDF by filename"
    )
    @ApiResponses({@ApiResponse(
            responseCode = "200",
            description = "File downloaded successfully"
    ), @ApiResponse(
            responseCode = "404",
            description = "File not found"
    )})
    public ResponseEntity<Resource> downloadBill(@PathVariable String fileName) {
        logger.info("Received request to download bill: {}", fileName);
        Resource resource = this.billingService.downloadBill(fileName);
        return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF).header("Content-Disposition", new String[]{"attachment; filename=\"" + fileName + "\""})).body(resource);
    }
}
