package com.ecommerce.auth.dto;

import com.ecommerce.user.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Signup request DTO
 * 
 * For WHOLESALER role, businessInfo should contain:
 * {
 *   "businessName": "ABC Wholesale",
 *   "gstNumber": "29ABCDE1234F1Z5",
 *   "taxId": "TAX123456",
 *   "address": {...},
 *   "contactPerson": "John Doe",
 *   "phone": "+1234567890"
 * }
 */
@Data
public class SignupRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;
    
    private Role role = Role.BUYER; // Default to BUYER
    
    private String phone;
    
    /**
     * JSON string for business information (required for WHOLESALER)
     */
    private String businessInfo;
}

