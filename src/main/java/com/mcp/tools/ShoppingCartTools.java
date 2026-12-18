package com.mcp.tools;

import com.mcp.model.CartItem;
import com.mcp.model.Product;
import com.mcp.service.CartService;
import com.mcp.service.ProductService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ShoppingCartTools {
    public CartService cartService;
    public ProductService productService;

    public ShoppingCartTools(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    // get all Products
    @Tool(
            name = "getProducts",
            description = "Retrieve all active products from the shopping catalog."
    )
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }

    // Search a Product
    @Tool(
            name = "searchProduct",
            description = "Search for a product by its exact name."
    )
    public String searchProduct(@ToolParam(description = "Product name") String productName) {
        if (productName == null || productName.isBlank()) {
            return "Product name is required.";
        }

        return productService.findByProductName(productName)
                .map(product ->
                        """
                        Product: %s
                        Product ID: %s
                        Category: %s
                        Price: ₹%s
                        Stock: %d
                        Description: %s
                        """.formatted(
                                product.getProductName(),
                                product.getProductId(),
                                product.getCategory(),
                                product.getPrice(),
                                product.getStock(),
                                product.getDescription()
                        )
                )
                .orElse("Product not found: " + productName);
    }

    // add product to cart
    @Tool(
            name = "addToCart",
            description = "Add a product to a user's shopping cart. " +
                    "If already present, increase its quantity."
    )
    public String addToCart(
            @ToolParam(description = "Unique user identifier") String userId,
            @ToolParam(description = "Product ID, for example IPHONE-001") String productId,
            @ToolParam(description = "Quantity to add. Must be greater than zero.") int quantity) {
        return cartService.addToCart(userId, productId, quantity);
    }

    // get cart details
    @Tool(
            name = "getCart",
            description = "Retrieve all items currently present in a user's shopping cart."
    )
    public List<CartItem> getCart(@ToolParam(description = "Unique user identifier") String userId) {
        return cartService.getCart(userId);
    }

    // get cart total price
    @Tool(
            name = "getCartTotal",
            description = "Calculate the total price of all products in a user's cart."
    )
    public BigDecimal getCartTotal(@ToolParam(description = "Unique user identifier") String userId) {
        return cartService.getCartTotal(userId);
    }

    // update cart quantity
    @Tool(
            name = "updateCartQuantity",
            description = "Update the quantity of a product already in a user's cart."
    )
    public String updateCartQuantity(
            @ToolParam(description = "Unique user identifier") String userId,
            @ToolParam(description = "Product ID") String productId,
            @ToolParam(description = "New quantity. Must be greater than zero.")
            int quantity) {
        return cartService.updateQuantity(userId, productId, quantity);
    }

    // remove item from cart
    @Tool(
            name = "removeFromCart",
            description = "Remove a product completely from a user's shopping cart."
    )
    public String removeFromCart(
            @ToolParam(description = "Unique user identifier") String userId,
            @ToolParam(description = "Product ID") String productId) {
        return cartService.removeFromCart(userId, productId);
    }

    // clear cart
    @Tool(
            name = "clearCart",
            description = "Remove all items from a user's shopping cart."
    )
    public String clearCart(@ToolParam(description = "Unique user identifier") String userId) {
        return cartService.clearCart(userId);
    }


    // search product knowledge
//    @Tool(
//            name = "searchProductKnowledge",
//            description =
//                    "Search product knowledge using semantic RAG retrieval. " +
//                            "Use this for product recommendations, product comparisons, " +
//                            "product descriptions, and product-related questions."
//    )
//    public String searchProductKnowledge(@ToolParam(description = "Natural language question about products") String query) {
//        return ragService.searchAsText(query, 5);
//    }


}
