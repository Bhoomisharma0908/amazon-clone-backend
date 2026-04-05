package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.pojo.product;

public interface productRepository extends JpaRepository<product, Long> {
}s