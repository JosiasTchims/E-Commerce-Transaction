package com.example.ecommerce.spring_transaction_project.exception;
 public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
 }