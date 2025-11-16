package com.ecommerce.user.entity;

import com.ecommerce.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.HashSet;
import java.util.Set;

/**
 * User entity representing all user types (ADMIN, SELLER, BUYER, WHOLESALER)
 * 
 * Business Info JSON structure for WHOLESALER:
 * {
 *   "businessName": "ABC Wholesale",
 *   "gstNumber": "29ABCDE1234F1Z5",
 *   "taxId": "TAX123456",
 *   "address": {...},
 *   "contactPerson": "John Doe",
 *   "phone": "+1234567890"
 * }
 */
@Entity
@Table(name = "users", indexes = {
    @Index(name = "idx_user_email", columnList = "email"),
    @Index(name = "idx_user_role", columnList = "role")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {
    
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(nullable = false, length = 255)
    private String passwordHash;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;
    
    /**
     * JSON field for business information (GST, tax details, etc.)
     * Used primarily for WHOLESALER role
     */
    @Column(name = "business_info", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String businessInfo;
    
    /**
     * Approval status - required for WHOLESALER accounts
     * Admin must approve before they can place orders
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean approved = true; // Default true for non-wholesaler roles
    
    /**
     * Account suspension flag
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean suspended = false;
    
    @Column(length = 20)
    private String phone;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<com.ecommerce.cart.entity.Cart> carts = new HashSet<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @Builder.Default
    private Set<com.ecommerce.order.entity.Order> orders = new HashSet<>();
}

