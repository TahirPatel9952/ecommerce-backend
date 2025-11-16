package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductListResponse;
import com.ecommerce.product.dto.ProductResponse;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.entity.ProductImage;
import com.ecommerce.product.entity.ProductVariant;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.repository.ProductVariantRepository;
import com.ecommerce.user.entity.Role;
import com.ecommerce.user.entity.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Product service
 * Handles product listing, search, and price calculation based on user role
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    
    private final ProductRepository productRepository;
    private final ProductVariantRepository productVariantRepository;
    private final PriceTierService priceTierService;
    private final ObjectMapper objectMapper;
    
    public Page<ProductListResponse> getProducts(Pageable pageable, Long categoryId, String search) {
        Page<Product> products;
        
        if (categoryId != null) {
            products = productRepository.findByCategoryIdAndIsActiveTrue(categoryId, pageable);
        } else if (search != null && !search.trim().isEmpty()) {
            products = productRepository.searchProducts(search, pageable);
        } else {
            products = productRepository.findByIsActiveTrue(pageable);
        }
        
        return products.map(this::toProductListResponse);
    }
    
    public ProductResponse getProductBySlug(String slug, User user) {
        Product product = productRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        if (!product.getIsActive()) {
            throw new RuntimeException("Product is not available");
        }
        
        return toProductResponse(product, user);
    }
    
    /**
     * Calculate price for a product variant based on user role and quantity
     */
    public BigDecimal calculatePrice(ProductVariant variant, Integer quantity, User user) {
        if (user == null || user.getRole() == Role.BUYER) {
            return variant.getRetailPrice();
        }
        
        if (user.getRole() == Role.WHOLESALER && variant.getWholesalePrice() != null) {
            // Check for price tiers
            return priceTierService.getPriceForQuantity(variant.getId(), quantity)
                    .orElse(variant.getWholesalePrice());
        }
        
        return variant.getRetailPrice();
    }
    
    private ProductListResponse toProductListResponse(Product product) {
        String primaryImage = product.getImages().stream()
                .filter(ProductImage::getIsPrimary)
                .map(ProductImage::getUrl)
                .findFirst()
                .orElse(product.getImages().stream()
                        .findFirst()
                        .map(ProductImage::getUrl)
                        .orElse(null));
        
        Integer totalStock = product.getVariants().stream()
                .mapToInt(ProductVariant::getStockQuantity)
                .sum();
        
        return ProductListResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .slug(product.getSlug())
                .description(product.getDescription())
                .categoryName(product.getCategory().getName())
                .basePrice(product.getBasePrice())
                .primaryImage(primaryImage)
                .totalStock(totalStock)
                .isActive(product.getIsActive())
                .build();
    }
    
    private ProductResponse toProductResponse(Product product, User user) {
        List<ProductResponse.ProductVariantResponse> variantResponses = product.getVariants().stream()
                .filter(ProductVariant::getIsActive)
                .map(variant -> {
                    try {
                        Object attributes = variant.getAttributes() != null 
                                ? objectMapper.readValue(variant.getAttributes(), Object.class)
                                : null;
                        
                        BigDecimal displayPrice = calculatePrice(variant, 1, user);
                        
                        return ProductResponse.ProductVariantResponse.builder()
                                .id(variant.getId())
                                .sku(variant.getSku())
                                .attributes(attributes)
                                .retailPrice(variant.getRetailPrice())
                                .wholesalePrice(variant.getWholesalePrice())
                                .stockQuantity(variant.getStockQuantity())
                                .minOrderQty(variant.getMinOrderQty())
                                .isActive(variant.getIsActive())
                                .priceTiers(variant.getPriceTiers().stream()
                                        .filter(tier -> tier.getIsActive())
                                        .map(tier -> ProductResponse.PriceTierResponse.builder()
                                                .id(tier.getId())
                                                .tierName(tier.getTierName())
                                                .minQty(tier.getMinQty())
                                                .maxQty(tier.getMaxQty())
                                                .unitPrice(tier.getUnitPrice())
                                                .build())
                                        .collect(Collectors.toList()))
                                .build();
                    } catch (Exception e) {
                        log.error("Error parsing variant attributes", e);
                        return null;
                    }
                })
                .filter(v -> v != null)
                .collect(Collectors.toList());
        
        List<String> imageUrls = product.getImages().stream()
                .sorted((a, b) -> a.getDisplayOrder().compareTo(b.getDisplayOrder()))
                .map(ProductImage::getUrl)
                .collect(Collectors.toList());
        
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .slug(product.getSlug())
                .description(product.getDescription())
                .category(ProductResponse.CategoryInfo.builder()
                        .id(product.getCategory().getId())
                        .name(product.getCategory().getName())
                        .slug(product.getCategory().getSlug())
                        .build())
                .basePrice(product.getBasePrice())
                .isActive(product.getIsActive())
                .images(imageUrls)
                .variants(variantResponses)
                .build();
    }
}

