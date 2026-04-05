package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
        import java.util.List;
import com.example.demo.pojo.product;
import com.example.demo.service.productService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class productController {

    @Autowired
    private productService service;

    @GetMapping
    public List<product> getProducts() {
        return service.getAllProducts();
    }

    @PostMapping
    public product addProduct(@RequestBody product product) {
        return service.saveProduct(product);
    }
}