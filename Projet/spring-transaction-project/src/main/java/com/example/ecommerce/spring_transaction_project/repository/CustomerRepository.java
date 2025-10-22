package com.example.ecommerce.spring_transaction_project.repository;
 import com.example.ecommerce.spring_transaction_project.entity.Customer;
 import org.springframework.data.jpa.repository.JpaRepository;
 import org.springframework.stereotype.Repository;
 @Repository
 public interface CustomerRepository extends JpaRepository<Customer, Long> {
 }