package com.ecommerce.order.dto;

import com.ecommerce.order.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String orderNumber;
    private Order.OrderStatus status;
    private Order.PaymentStatus paymentStatus;
    private BigDecimal totalAmount;
    private BigDecimal subtotal;
    private BigDecimal taxAmount;
    private BigDecimal shippingAmount;
    private BigDecimal discountAmount;
    private Map<String, Object> shippingAddress;
    private String couponCode;
    private List<OrderItemResponse> items;
    private LocalDateTime createdAt;
    private PaymentIntentResponse paymentIntent; // For frontend to complete payment
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemResponse {
        private Long id;
        private Long productVariantId;
        private String productName;
        private String sku;
        private Object attributes;
        private Integer qty;
        private BigDecimal unitPrice;
        private BigDecimal totalPrice;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentIntentResponse {
        private String clientSecret; // For Stripe
        private String paymentIntentId;
        private String paymentUrl; // For PayPal redirect
    }
}

