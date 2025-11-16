package com.ecommerce.user.entity;

/**
 * User roles in the system
 */
public enum Role {
    ADMIN,           // Full access, manage everything
    SELLER,          // Manage products, stock, prices (may be same as ADMIN)
    BUYER,           // Retail customer: browse, cart, checkout
    WHOLESALER       // B2B: bulk pricing, quotes, bulk orders
}

