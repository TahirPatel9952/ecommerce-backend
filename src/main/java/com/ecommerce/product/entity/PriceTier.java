package com.ecommerce.product.entity;

import com.ecommerce.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Price tier entity for bulk/wholesale pricing
 * Defines pricing based on quantity ranges
 * 
 * Example:
 * - Tier 1: 1-9 units -> $10/unit
 * - Tier 2: 10-49 units -> $8/unit
 * - Tier 3: 50+ units -> $6/unit
 */
@Entity
@Table(name = "price_tiers", indexes = {
    @Index(name = "idx_tier_variant", columnList = "product_variant_id"),
    @Index(name = "idx_tier_min_qty", columnList = "min_qty")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PriceTier extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_variant_id", nullable = false)
    private ProductVariant productVariant;
    
    @Column(name = "tier_name", length = 50)
    private String tierName; // e.g., "Bulk 10-49", "Bulk 50+"
    
    @Column(name = "min_qty", nullable = false)
    private Integer minQty;
    
    /**
     * Maximum quantity for this tier (null means no upper limit)
     */
    @Column(name = "max_qty")
    private Integer maxQty;
    
    @Column(name = "unit_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal unitPrice;
    
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;
}

