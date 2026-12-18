package com.mcp.service;


import com.mcp.model.Product;
import com.mcp.repository.CartItemRepository;
import com.mcp.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {
    public final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public Optional<Product> findByProductId(String productId) {
        return productRepository.findByProductId(productId);
    }

    public Optional<Product> findByProductName(String productName) {
        return productRepository.findByProductNameIgnoreCase(productName);
    }

    public List<Product> getAllProducts() {
        return productRepository.findByActiveTrue();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category)
                .stream()
                .filter(Product::isActive)
                .toList();
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }



}
