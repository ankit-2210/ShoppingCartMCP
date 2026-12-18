package com.mcp.repository;

import com.mcp.model.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface CartItemRepository extends MongoRepository<CartItem, String> {
    Optional<CartItem> findByUserIdAndProductId(String userId, String productId);

    List<CartItem> findByUserId(String userId);

    void deleteByUserIdAndProductId(String userId, String productId);
    void deleteByUserId(String userId);


}
