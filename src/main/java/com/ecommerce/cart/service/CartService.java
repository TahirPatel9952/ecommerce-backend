package com.ecommerce.cart.service;

import com.ecommerce.cart.dto.CartItemRequest;
import com.ecommerce.cart.dto.CartResponse;
import com.ecommerce.cart.entity.Cart;
import com.ecommerce.cart.entity.CartItem;
import com.ecommerce.cart.repository.CartRepository;
import com.ecommerce.product.entity.ProductVariant;
import com.ecommerce.product.repository.ProductVariantRepository;
import com.ecommerce.product.service.ProductService;
import com.ecommerce.user.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.stream.Collectors;

/**
 * Cart service
 * Manages shopping cart operations
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {
    
    private final CartRepository cartRepository;
    private final ProductVariantRepository productVariantRepository;
    private final ProductService productService;
    
    @Transactional
    public CartResponse getCart(User user) {
        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> Cart.builder().user(user).build());
        
        if (cart.getId() == null) {
            cart = cartRepository.save(cart);
        }
        
        return toCartResponse(cart, user);
    }
    
    @Transactional
    public CartResponse addItem(User user, CartItemRequest request) {
        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder().user(user).build();
                    return cartRepository.save(newCart);
                });
        
        ProductVariant variant = productVariantRepository.findById(request.getProductVariantId())
                .orElseThrow(() -> new RuntimeException("Product variant not found"));
        
        if (!variant.getIsActive()) {
            throw new RuntimeException("Product variant is not available");
        }
        
        if (variant.getStockQuantity() < request.getQty()) {
            throw new RuntimeException("Insufficient stock");
        }
        
        // Check if item already exists in cart
        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getProductVariant().getId().equals(variant.getId()))
                .findFirst()
                .orElse(null);
        
        BigDecimal unitPrice = productService.calculatePrice(variant, request.getQty(), user);
        
        if (existingItem != null) {
            existingItem.setQty(existingItem.getQty() + request.getQty());
            existingItem.setPrice(unitPrice);
        } else {
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .productVariant(variant)
                    .qty(request.getQty())
                    .price(unitPrice)
                    .build();
            cart.getItems().add(newItem);
        }
        
        cart = cartRepository.save(cart);
        return toCartResponse(cart, user);
    }
    
    @Transactional
    public CartResponse updateItem(User user, Long itemId, Integer qty) {
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        if (qty <= 0) {
            cart.getItems().remove(item);
        } else {
            if (item.getProductVariant().getStockQuantity() < qty) {
                throw new RuntimeException("Insufficient stock");
            }
            item.setQty(qty);
            BigDecimal unitPrice = productService.calculatePrice(item.getProductVariant(), qty, user);
            item.setPrice(unitPrice);
        }
        
        cart = cartRepository.save(cart);
        return toCartResponse(cart, user);
    }
    
    @Transactional
    public void removeItem(User user, Long itemId) {
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        cart.getItems().remove(item);
        cartRepository.save(cart);
    }
    
    private CartResponse toCartResponse(Cart cart, User user) {
        BigDecimal subtotal = cart.getItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQty())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal discountAmount = cart.getDiscountAmount() != null ? cart.getDiscountAmount() : BigDecimal.ZERO;
        BigDecimal total = subtotal.subtract(discountAmount);
        
        return CartResponse.builder()
                .id(cart.getId())
                .items(cart.getItems().stream()
                        .map(item -> {
                            // TODO: Get product name and image from variant
                            return CartResponse.CartItemResponse.builder()
                                    .id(item.getId())
                                    .productVariantId(item.getProductVariant().getId())
                                    .productName(item.getProductVariant().getProduct().getName())
                                    .sku(item.getProductVariant().getSku())
                                    .qty(item.getQty())
                                    .unitPrice(item.getPrice())
                                    .totalPrice(item.getPrice().multiply(BigDecimal.valueOf(item.getQty())))
                                    .build();
                        })
                        .collect(Collectors.toList()))
                .subtotal(subtotal)
                .discountAmount(discountAmount)
                .total(total)
                .couponCode(cart.getCouponCode())
                .build();
    }
}

