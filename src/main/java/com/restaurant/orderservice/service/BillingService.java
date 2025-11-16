package com.restaurant.orderservice.service;


import com.restaurant.orderservice.dto.BillingRequestDTO;
import com.restaurant.orderservice.dto.BillingResponseDTO;
import org.springframework.core.io.Resource;

public interface BillingService {
    BillingResponseDTO generateBillAndUpdateStatus(BillingRequestDTO requestDTO);

    Resource downloadBill(String fileName);
}
