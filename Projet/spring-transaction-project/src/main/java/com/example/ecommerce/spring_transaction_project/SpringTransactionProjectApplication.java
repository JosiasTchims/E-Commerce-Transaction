package com.example.ecommerce.spring_transaction_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement  // ← Cette ligne est importante !
public class SpringTransactionProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringTransactionProjectApplication.class, args);
    }
}