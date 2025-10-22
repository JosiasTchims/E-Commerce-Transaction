package com.example.ecommerce.spring_transaction_project.service;

import com.example.ecommerce.spring_transaction_project.dto.OrderRequest;
import com.example.ecommerce.spring_transaction_project.dto.OrderResponse;
import com.example.ecommerce.spring_transaction_project.entity.*;
import com.example.ecommerce.spring_transaction_project.exception.*;
import com.example.ecommerce.spring_transaction_project.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class orderService {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final InvoiceRepository invoiceRepository;

    @Transactional // important pour que tout soit atomique
    public OrderResponse processOrder(OrderRequest request) {

        log.info("Traitement de la commande...");

        // 1️⃣ Récupérer le client et le produit
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        Double totalAmount = product.getPrice() * request.getQuantity();

        // 2️⃣ Vérifier le solde du client et débiter
        if (customer.getBalance() < totalAmount) {
            throw new InsufficientBalanceException("Solde insuffisant");
        }
        customer.setBalance(customer.getBalance() - totalAmount);
        customerRepository.save(customer);
        log.info("✓ Carte débitée");

        // 3️⃣ Vérifier et mettre à jour le stock
        if (product.getStock() < request.getQuantity()) {
            throw new InsufficientStockException("Stock insuffisant");
        }
        product.setStock(product.getStock() - request.getQuantity());
        productRepository.save(product);
        log.info("✓ Stock mis à jour");

        // 4️⃣ Créer la commande
        Order order = Order.builder()
                .customer(customer)
                .product(product)
                .quantity(request.getQuantity())
                .totalAmount(totalAmount)
                .orderDate(LocalDateTime.now())
                .status(OrderStatus.PENDING)
                .build();
        order = orderRepository.save(order);

        // 5️⃣ Générer la facture
        if (request.isSimulateInvoiceError()) {
            throw new InvoiceGenerationException("Erreur facture (simulée)");
        }

        String invoiceNumber = "INV-" + UUID.randomUUID().toString().substring(0, 8);
        Invoice invoice = Invoice.builder()
                .order(order)
                .invoiceNumber(invoiceNumber)
                .generatedDate(LocalDateTime.now())
                .details("Facture pour " + customer.getName())
                .build();
        invoiceRepository.save(invoice);
        log.info("✓ Facture générée");

        // 6️⃣ Finaliser la commande
        order.setStatus(OrderStatus.COMPLETED);
        orderRepository.save(order);

        // 7️⃣ Retourner la réponse
        return OrderResponse.builder()
                .orderId(order.getId())
                .invoiceNumber(invoiceNumber)
                .totalAmount(totalAmount)
                .status("SUCCESS")
                .message("Commande réussie")
                .build();
    }
}
