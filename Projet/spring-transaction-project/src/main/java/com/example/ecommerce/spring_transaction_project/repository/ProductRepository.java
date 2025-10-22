
 package com.example.ecommerce.spring_transaction_project.repository;
 import com.example.ecommerce.spring_transaction_project.entity.Product;
 import org.springframework.data.jpa.repository.JpaRepository;
 import org.springframework.stereotype.Repository;
 @Repository
 public interface ProductRepository extends JpaRepository<Product, Long> {
}