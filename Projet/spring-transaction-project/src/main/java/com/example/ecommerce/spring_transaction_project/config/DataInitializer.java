 package com.example.ecommerce.spring_transaction_project.config;
 import com.example.ecommerce.spring_transaction_project.entity.*;
 import com.example.ecommerce.spring_transaction_project.repository.*;
 import lombok.RequiredArgsConstructor;
 import lombok.extern.slf4j.Slf4j;
 import org.springframework.boot.CommandLineRunner;
 import org.springframework.stereotype.Component;
 @Component
 @RequiredArgsConstructor
 @Slf4j
 public class DataInitializer implements CommandLineRunner {
    
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    
    @Override
    public void run(String... args) {
        log.info("Création des données de test...");
        
        Product laptop = Product.builder()
            .name("Laptop Dell")
            .price(1200.00)
            .stock(10)
            .build();
        productRepository.save(laptop);
        
        Customer john = Customer.builder()
            .name("John Doe")
            .email("john@example.com")
            .balance(100000.00)
            .cardNumber("1234-5678")
            .build();
        customerRepository.save(john);
        
        log.info("✓ Données créées !");
    }
 }