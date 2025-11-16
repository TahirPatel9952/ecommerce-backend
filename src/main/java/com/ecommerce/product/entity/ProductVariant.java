package com.ecommerce.product.entity;

import com.ecommerce.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;

/**
 * Product variant entity
 * Represents different variations of a product (size, color, material, etc.)
 * 
 * Attributes JSON structure:
 * {
 *   "size": "Large",
 *   "color": "Blue",
 *   "material": "Cotton"
 * }
 */
@Entity
@Table(name = "product_variants", indexes = {
    @Index(name = "idx_variant_sku", columnList = "sku", unique = true),
    @Index(name = "idx_variant_product", columnList = "product_id"),
    @Index(name = "idx_variant_stock", columnList = "stock_quantity")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariant extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @Column(nullable = false, unique = true, length = 50)
    private String sku;
    
    /**
     * JSON field for variant attributes (size, color, etc.)
     */
    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String attributes;
    
    /**
     * Retail price - for BUYER role
     */
    @Column(name = "retail_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal retailPrice;
    
    /**
     * Wholesale base price - for WHOLESALER role
     * Actual price may vary based on price tiers
     */
    @Column(name = "wholesale_price", precision = 10, scale = 2)
    private BigDecimal wholesalePrice;
    
    /**
     * Current stock quantity
     */
    @Column(name = "stock_quantity", nullable = false)
    @Builder.Default
    private Integer stockQuantity = 0;
    
    /**
     * Minimum order quantity for wholesalers
     */
    @Column(name = "min_order_qty")
    private Integer minOrderQty;
    
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;
    
    @OneToMany(mappedBy = "productVariant", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private java.util.Set<PriceTier> priceTiers = new java.util.HashSet<>();
}

