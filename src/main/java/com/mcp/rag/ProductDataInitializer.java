package com.mcp.rag;

import com.mcp.model.Product;
import com.mcp.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class ProductDataInitializer implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(ProductDataInitializer.class);
    private final ProductRepository productRepository;

    public ProductDataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {

        if (productRepository.count() > 0) {
            log.info("Products already exist. Skipping product initialization.");
            return;
        }

        List<Product> products = List.of(
                new Product(
                        "IPHONE-001",
                        "iPhone",
                        "Smartphone",
                        "Apple iPhone with powerful performance and advanced camera.",
                        new BigDecimal("79999"),
                        20,
                        true
                ),

                new Product(
                        "MACBOOK-001",
                        "MacBook Air",
                        "Laptop",
                        "Apple MacBook Air with lightweight design and high performance.",
                        new BigDecimal("129999"),
                        10,
                        true
                ),

                new Product(
                        "BOAT-001",
                        "Boat Airdopes",
                        "Earbuds",
                        "Wireless earbuds with Bluetooth connectivity and long battery life.",
                        new BigDecimal("1999"),
                        50,
                        true
                ),

                new Product(
                        "SAMSUNG-001",
                        "Samsung Galaxy",
                        "Smartphone",
                        "Samsung Galaxy smartphone with AMOLED display and modern features.",
                        new BigDecimal("59999"),
                        15,
                        true
                )
        );

        productRepository.saveAll(products);

        log.info("{} products initialized successfully.", products.size());
    }
}