package com.rizvi.controller;

import com.rizvi.service.ShoppingCart;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {

    private final ObjectProvider<ShoppingCart> cartProvider;

    public CartController(ObjectProvider<ShoppingCart> cartProvider) {
        this.cartProvider = cartProvider;
    }

    @PostMapping("/cart/add")
    public String addToCart(HttpServletRequest request) {
        // Get session-specific cart
        HttpSession session = request.getSession();
        String sessionId = session.getId();

        ShoppingCart cart = cartProvider.getObject();
        cart.addItem("Product for session: " + sessionId);

        return "Item added to your personal cart";
    }
}