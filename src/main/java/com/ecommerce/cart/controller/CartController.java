package com.ecommerce.cart.controller;

import com.ecommerce.cart.dto.CartItemRequest;
import com.ecommerce.cart.dto.CartResponse;
import com.ecommerce.cart.service.CartService;
import com.ecommerce.common.dto.ApiResponse;
import com.ecommerce.security.CurrentUser;
import com.ecommerce.user.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Cart controller
 * Manages shopping cart operations
 */
@RestController
@RequestMapping("/api/v1/cart")
@RequiredArgsConstructor
public class CartController {
    
    private final CartService cartService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<CartResponse>> getCart(@CurrentUser User user) {
        CartResponse cart = cartService.getCart(user);
        return ResponseEntity.ok(ApiResponse.success(cart));
    }
    
    @PostMapping("/items")
    public ResponseEntity<ApiResponse<CartResponse>> addItem(
            @CurrentUser User user,
            @Valid @RequestBody CartItemRequest request) {
        CartResponse cart = cartService.addItem(user, request);
        return ResponseEntity.ok(ApiResponse.success("Item added to cart", cart));
    }
    
    @PutMapping("/items/{id}")
    public ResponseEntity<ApiResponse<CartResponse>> updateItem(
            @CurrentUser User user,
            @PathVariable Long id,
            @RequestParam Integer qty) {
        CartResponse cart = cartService.updateItem(user, id, qty);
        return ResponseEntity.ok(ApiResponse.success("Cart updated", cart));
    }
    
    @DeleteMapping("/items/{id}")
    public ResponseEntity<ApiResponse<Void>> removeItem(
            @CurrentUser User user,
            @PathVariable Long id) {
        cartService.removeItem(user, id);
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart", null));
    }
}

