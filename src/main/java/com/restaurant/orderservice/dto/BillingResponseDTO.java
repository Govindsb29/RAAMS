package com.restaurant.orderservice.dto;

import com.restaurant.orderservice.enums.OrderStatus;

public class BillingResponseDTO {
    private Long orderId;
    private String status;
    private String message;
    private String pdfFileName;

    public BillingResponseDTO() {
    }

    public BillingResponseDTO(Long orderId, String status, String message, String pdfFileName) {
        this.orderId = orderId;
        this.status = status;
        this.message = message;
        this.pdfFileName = pdfFileName;
    }

    public BillingResponseDTO(Long id, OrderStatus status, String message, String fileName) {
    }

    public Long getOrderId() {
        return this.orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPdfFileName() {
        return this.pdfFileName;
    }

    public void setPdfFileName(String pdfFileName) {
        this.pdfFileName = pdfFileName;
    }
}
