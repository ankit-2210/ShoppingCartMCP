package com.mcp.repository;

import com.mcp.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findByProductId(String productId);
    Optional<Product> findByProductNameIgnoreCase(String productName);

    List<Product> findByCategoryIgnoreCase(String category);
    List<Product> findByActiveTrue();


}
