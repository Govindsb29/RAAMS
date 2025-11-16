package com.restaurant.orderservice.dto;

import jakarta.validation.constraints.NotNull;

public class BillingRequestDTO {
    private @NotNull(
            message = "Order ID cannot be null"
    ) Long orderId;
    private @NotNull(
            message = "Status cannot be null"
    ) String status;
    private String paymentMode;

    public BillingRequestDTO() {
    }

    public BillingRequestDTO(Long orderId, String status, String paymentMode) {
        this.orderId = orderId;
        this.status = status;
        this.paymentMode = paymentMode;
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

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
}
