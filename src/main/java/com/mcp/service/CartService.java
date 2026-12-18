package com.mcp.service;

import com.mcp.model.CartItem;
import com.mcp.model.Product;
import com.mcp.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class CartService {
    public CartItemRepository cartItemRepository;
    public ProductService productService;

    public CartService(CartItemRepository cartItemRepository, ProductService productService) {
        this.cartItemRepository = cartItemRepository;
        this.productService = productService;
    }

    public String addToCart(String userId, String productId, int quantity) {
        if (quantity <= 0) {
            return "Quantity must be greater than zero.";
        }

        Product product = productService.findByProductId(productId)
                .orElse(null);

        if (product == null || !product.isActive()) {
            return "Product not found: " + productId;
        }

        if (product.getStock() < quantity) {
            return "Insufficient stock. Available quantity: " + product.getStock();
        }

        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId)
                .orElse(null);

        if (cartItem == null) {
            cartItem = new CartItem();

            cartItem.setUserId(userId);
            cartItem.setProductId(product.getProductId());
            cartItem.setProductName(product.getProductName());
            cartItem.setQuantity(quantity);
        }
        else {
            int newQuantity = cartItem.getQuantity() + quantity;
            if (newQuantity > product.getStock()) {
                return "Cannot add " + quantity + " more. Available stock: " + product.getStock();
            }

            cartItem.setQuantity(newQuantity);
        }

        BigDecimal totalPrice = product.getPrice()
                        .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

        cartItem.setPrice(totalPrice);
        cartItemRepository.save(cartItem);
        return quantity + " x " + product.getProductName() + " added to cart. Cart item total: ₹" + totalPrice;
    }

    public String updateQuantity(String userId, String productId, int quantity) {
        if (quantity <= 0) {
            return "Quantity must be greater than zero.";
        }

        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId)
                .orElse(null);
        if (cartItem == null) {
            return "Product is not present in the cart.";
        }

        Product product = productService.findByProductId(productId)
                .orElse(null);
        if (product == null) {
            return "Product not found.";
        }

        if (quantity > product.getStock()) {
            return "Requested quantity exceeds available stock: " + product.getStock();
        }

        cartItem.setQuantity(quantity);
        cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(quantity)));

        cartItemRepository.save(cartItem);
        return "Cart quantity updated. " + product.getProductName() + " quantity: " + quantity + ", total: ₹" + cartItem.getPrice();
    }

    public String removeFromCart(String userId, String productId) {
        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId)
                .orElse(null);

        if (cartItem == null) {
            return "Product is not present in the cart.";
        }

        cartItemRepository.deleteByUserIdAndProductId(userId, productId);
        return cartItem.getProductName() + " removed from cart.";
    }

    public List<CartItem> getCart(String userId) {
        return cartItemRepository.findByUserId(userId);
    }

    public BigDecimal getCartTotal(String userId) {
        return cartItemRepository.findByUserId(userId)
                .stream()
                .map(CartItem::getPrice)
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );
    }

    public String clearCart(String userId) {
        List<CartItem> items = cartItemRepository.findByUserId(userId);
        if (items.isEmpty()) {
            return "Cart is already empty.";
        }

        cartItemRepository.deleteByUserId(userId);
        return "Cart cleared successfully.";
    }



}
