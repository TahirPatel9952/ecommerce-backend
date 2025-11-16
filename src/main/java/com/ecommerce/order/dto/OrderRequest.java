package com.ecommerce.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

/**
 * Order creation request
 */
@Data
public class OrderRequest {
    @Valid
    @NotNull(message = "Shipping address is required")
    private ShippingAddress shippingAddress;
    
    private String couponCode;
    
    @Data
    public static class ShippingAddress {
        @NotBlank(message = "Name is required")
        private String name;
        
        @NotBlank(message = "Street is required")
        private String street;
        
        @NotBlank(message = "City is required")
        private String city;
        
        @NotBlank(message = "State is required")
        private String state;
        
        @NotBlank(message = "Zip code is required")
        private String zipCode;
        
        @NotBlank(message = "Country is required")
        private String country;
        
        private String phone;
    }
}

