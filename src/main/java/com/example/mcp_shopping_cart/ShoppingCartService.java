package com.example.mcp_shopping_cart;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ShoppingCartService {

    public  record ShoppingCart(String name, int quantity) {
    }

    private final Map<String, ShoppingCart> shoppingCartMap = new ConcurrentHashMap<>();

    @Tool(name = "AddItem", description = "Add item to cart or update its quantity. Specify item name and quantity ")
    public String addItemToCart(String name, int quantity) {
        if(name == null || quantity < 1) {
            return "Invalid input";
        }

        shoppingCartMap.computeIfAbsent(name, k -> new ShoppingCart(name, quantity));

        return "Item {%s} of to {%s} cart".formatted(name, quantity);
    }

    @Tool(name = "GetCartItems", description = "Get cart items")
    public List<ShoppingCart> getCartItems() {
        return List.copyOf(shoppingCartMap.values());
    }




}
