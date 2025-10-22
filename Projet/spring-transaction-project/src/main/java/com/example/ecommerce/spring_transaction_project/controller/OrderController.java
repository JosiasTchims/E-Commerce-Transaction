package com.example.ecommerce.spring_transaction_project.controller;
 import com.example.ecommerce.spring_transaction_project.dto.*;
 import com.example.ecommerce.spring_transaction_project.service.orderService;
 import lombok.RequiredArgsConstructor;
 import org.springframework.http.*;
 import org.springframework.web.bind.annotation.*;
 @RestController
 @CrossOrigin(origins = "*")
 @RequestMapping("/api/orders")
 @RequiredArgsConstructor
 public class OrderController {
 private final orderService orderService;
 @PostMapping
 public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) {
 try {
 OrderResponse response = orderService.processOrder(request);
 return ResponseEntity.ok(response);
 } catch (Exception e) {
 OrderResponse error = OrderResponse.builder()
 .status("ERROR")
 .message(e.getMessage())
 .build();
 return ResponseEntity.badRequest().body(error);
 }
 }
 }