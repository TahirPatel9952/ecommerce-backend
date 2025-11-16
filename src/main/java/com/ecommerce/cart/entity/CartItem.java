package com.ecommerce.cart.entity;

import com.ecommerce.common.BaseEntity;
import com.ecommerce.product.entity.ProductVariant;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Cart item entity
 * Represents a product variant added to cart with quantity
 */
@Entity
@Table(name = "cart_items", indexes = {
    @Index(name = "idx_cart_item_cart", columnList = "cart_id"),
    @Index(name = "idx_cart_item_variant", columnList = "product_variant_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_variant_id", nullable = false)
    private ProductVariant productVariant;
    
    @Column(nullable = false)
    private Integer qty;
    
    /**
     * Price at time of adding to cart (snapshot)
     * This ensures price consistency even if product price changes
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
}

