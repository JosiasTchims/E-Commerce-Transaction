package com.example.ecommerce.spring_transaction_project.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Client qui passe la commande
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // Produit commandé
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Quantité commandée
    @Column(nullable = false)
    private Integer quantity;

    // Montant total de la commande
    @Column(nullable = false)
    private Double totalAmount;

    // Date et heure de la commande
    @Column(nullable = false)
    private LocalDateTime orderDate;

    // Statut de la commande : PENDING, COMPLETED, FAILED, CANCELLED
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    // Optionnel : Identifiant de facture
    private String invoiceId;
}
