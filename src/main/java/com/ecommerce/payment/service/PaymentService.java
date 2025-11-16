package com.ecommerce.payment.service;

import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.entity.Order;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;

/**
 * Payment service
 * Handles payment processing with Stripe
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    
    @Value("${stripe.api-key}")
    private String stripeApiKey;
    
    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeApiKey;
    }
    
    /**
     * Create a Stripe payment intent for an order
     */
    public OrderResponse.PaymentIntentResponse createPaymentIntent(Order order) {
        try {
            // Convert amount to cents (Stripe uses smallest currency unit)
            long amountInCents = order.getTotalAmount().multiply(BigDecimal.valueOf(100)).longValue();
            
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(amountInCents)
                    .setCurrency("usd")
                    .putMetadata("orderId", order.getId().toString())
                    .putMetadata("orderNumber", order.getOrderNumber())
                    .build();
            
            PaymentIntent paymentIntent = PaymentIntent.create(params);
            
            return OrderResponse.PaymentIntentResponse.builder()
                    .clientSecret(paymentIntent.getClientSecret())
                    .paymentIntentId(paymentIntent.getId())
                    .build();
        } catch (StripeException e) {
            log.error("Failed to create payment intent", e);
            throw new RuntimeException("Failed to create payment intent: " + e.getMessage());
        }
    }
    
    /**
     * Handle Stripe webhook event
     * This should be called from the webhook controller
     */
    public void handleWebhook(String eventType, String paymentIntentId, Order order) {
        // TODO: Implement webhook handling
        // Validate webhook signature
        // Update order status based on event type
        // Create transaction record
    }
}

