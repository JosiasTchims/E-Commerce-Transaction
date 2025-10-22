package com.example.ecommerce.spring_transaction_project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long orderId;
    private String invoiceNumber;
    private Double totalAmount;
    private String status;
    private String message;
}
