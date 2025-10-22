package com.example.ecommerce.spring_transaction_project.entity;
 import jakarta.persistence.*;
 import lombok.*;
 import java.time.LocalDateTime;
 @Entity
 @Table(name = "invoices")
 @Data
 @NoArgsConstructor
 @AllArgsConstructor
 @Builder
 public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;
    
    @Column(nullable = false, unique = true)
    private String invoiceNumber;
    
    @Column(nullable = false)
    private LocalDateTime generatedDate;
    
    @Column(length = 1000)
    private String details;
 }