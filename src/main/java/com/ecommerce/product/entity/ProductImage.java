package com.ecommerce.product.entity;

import com.ecommerce.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * Product image entity
 * Stores image URLs (S3 or local storage paths)
 */
@Entity
@Table(name = "product_images")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductImage extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @Column(nullable = false, length = 500)
    private String url;
    
    @Column(name = "thumbnail_url", length = 500)
    private String thumbnailUrl;
    
    /**
     * Display order for sorting images
     */
    @Column(name = "display_order", nullable = false)
    @Builder.Default
    private Integer displayOrder = 0;
    
    @Column(name = "is_primary", nullable = false)
    @Builder.Default
    private Boolean isPrimary = false;
}

