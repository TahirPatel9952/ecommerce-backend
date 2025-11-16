package com.ecommerce.product.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private CategoryInfo category;
    private BigDecimal basePrice;
    private Boolean isActive;
    private List<String> images;
    private List<ProductVariantResponse> variants;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CategoryInfo {
        private Long id;
        private String name;
        private String slug;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProductVariantResponse {
        private Long id;
        private String sku;
        private Object attributes; // Map of size, color, etc.
        private BigDecimal retailPrice;
        private BigDecimal wholesalePrice;
        private Integer stockQuantity;
        private Integer minOrderQty;
        private Boolean isActive;
        private List<PriceTierResponse> priceTiers;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PriceTierResponse {
        private Long id;
        private String tierName;
        private Integer minQty;
        private Integer maxQty;
        private BigDecimal unitPrice;
    }
}

