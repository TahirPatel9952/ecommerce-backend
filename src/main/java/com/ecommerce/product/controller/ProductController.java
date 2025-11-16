package com.ecommerce.product.controller;

import com.ecommerce.common.dto.ApiResponse;
import com.ecommerce.product.dto.ProductListResponse;
import com.ecommerce.product.dto.ProductResponse;
import com.ecommerce.product.service.ProductService;
import com.ecommerce.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

/**
 * Product controller
 * Public endpoints for browsing products
 */
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProductListResponse>>> getProducts(
            @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sort) {
        // TODO: Implement sorting
        Page<ProductListResponse> products = productService.getProducts(pageable, categoryId, search);
        return ResponseEntity.ok(ApiResponse.success(products));
    }
    
    @GetMapping("/{slug}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductBySlug(
            @PathVariable String slug,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {
        ProductResponse product = productService.getProductBySlug(slug, 
                userPrincipal != null ? userPrincipal.getUser() : null);
        return ResponseEntity.ok(ApiResponse.success(product));
    }
}

