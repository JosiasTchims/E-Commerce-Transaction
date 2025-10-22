package com.example.ecommerce.spring_transaction_project.exception;
 public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {
        super(message);
    }
 }