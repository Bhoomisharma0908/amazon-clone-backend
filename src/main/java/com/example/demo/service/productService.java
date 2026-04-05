package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.demo.pojo.product;
import com.example.demo.repository.productRepository;

@Service
public class productService {

    @Autowired
    private productRepository repo;

    public List<product> getAllProducts() {
        return repo.findAll();
    }

    public product saveProduct(product product) {
        return repo.save(product);
    }
}