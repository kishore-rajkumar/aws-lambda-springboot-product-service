package com.example.productservice.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
	
	private final Map<String, String> products = new HashMap<>();
	
	public ProductController() {
        products.put("1", "Laptop");
        products.put("2", "Mouse");
        products.put("3", "Keyboard");
    }
	
	@GetMapping("/products/{id}")
    public String getProductById(@PathVariable String id) {
        String productName = products.getOrDefault(id, "Product Not Found");
        System.out.println("Fetching product with ID: " + id + " -> " + productName);
        return productName;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot Lambda!";
    }

}
