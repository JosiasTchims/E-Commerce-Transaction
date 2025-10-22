package com.example.ecommerce.spring_transaction_project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    private Long customerId;
    private Long productId;
    private Integer quantity;
    private boolean simulateInvoiceError;
}
