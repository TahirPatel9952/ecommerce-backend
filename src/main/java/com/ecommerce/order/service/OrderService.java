package com.ecommerce.order.service;

import com.ecommerce.cart.entity.Cart;
import com.ecommerce.cart.repository.CartRepository;
import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.entity.OrderItem;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.payment.service.PaymentService;
import com.ecommerce.product.service.ProductService;
import com.ecommerce.user.entity.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

/**
 * Order service
 * Handles order creation, payment initiation, and order management
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductService productService;
    private final PaymentService paymentService;
    private final ObjectMapper objectMapper;
    
    @Transactional
    public OrderResponse createOrder(User user, OrderRequest request) {
        // Get user's cart
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart is empty"));
        
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }
        
        // Validate stock and calculate totals
        BigDecimal subtotal = BigDecimal.ZERO;
        for (var cartItem : cart.getItems()) {
            if (cartItem.getProductVariant().getStockQuantity() < cartItem.getQty()) {
                throw new RuntimeException("Insufficient stock for " + cartItem.getProductVariant().getSku());
            }
            subtotal = subtotal.add(cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQty())));
        }
        
        // Calculate tax and shipping (simplified - should be configurable)
        BigDecimal taxAmount = subtotal.multiply(BigDecimal.valueOf(0.10)); // 10% tax
        BigDecimal shippingAmount = BigDecimal.valueOf(10.00); // Fixed shipping
        BigDecimal discountAmount = cart.getDiscountAmount() != null ? cart.getDiscountAmount() : BigDecimal.ZERO;
        BigDecimal totalAmount = subtotal.add(taxAmount).add(shippingAmount).subtract(discountAmount);
        
        // Create order
        String orderNumber = generateOrderNumber();
        Order order = Order.builder()
                .user(user)
                .orderNumber(orderNumber)
                .status(Order.OrderStatus.PENDING)
                .paymentStatus(Order.PaymentStatus.PENDING)
                .subtotal(subtotal)
                .taxAmount(taxAmount)
                .shippingAmount(shippingAmount)
                .discountAmount(discountAmount)
                .totalAmount(totalAmount)
                .shippingAddress(serializeShippingAddress(request.getShippingAddress()))
                .couponCode(cart.getCouponCode())
                .build();
        
        // Create order items
        for (var cartItem : cart.getItems()) {
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .productVariant(cartItem.getProductVariant())
                    .qty(cartItem.getQty())
                    .unitPrice(cartItem.getPrice())
                    .totalPrice(cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQty())))
                    .build();
            order.getItems().add(orderItem);
            
            // Update stock
            cartItem.getProductVariant().setStockQuantity(
                    cartItem.getProductVariant().getStockQuantity() - cartItem.getQty()
            );
        }
        
        order = orderRepository.save(order);
        
        // Create payment intent
        OrderResponse.PaymentIntentResponse paymentIntent = paymentService.createPaymentIntent(order);
        
        // Clear cart
        cart.getItems().clear();
        cartRepository.save(cart);
        
        return toOrderResponse(order, paymentIntent);
    }
    
    public OrderResponse getOrder(Long orderId, User user) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        // Check if user owns the order or is admin
        if (!order.getUser().getId().equals(user.getId()) && 
            user.getRole() != com.ecommerce.user.entity.Role.ADMIN) {
            throw new RuntimeException("Unauthorized");
        }
        
        return toOrderResponse(order, null);
    }
    
    private String generateOrderNumber() {
        String prefix = "ORD";
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String random = String.format("%06d", (int)(Math.random() * 1000000));
        return String.format("%s-%s-%s", prefix, date, random);
    }
    
    private String serializeShippingAddress(OrderRequest.ShippingAddress address) {
        try {
            return objectMapper.writeValueAsString(address);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize shipping address", e);
        }
    }
    
    private OrderResponse toOrderResponse(Order order, OrderResponse.PaymentIntentResponse paymentIntent) {
        try {
            Object shippingAddress = order.getShippingAddress() != null
                    ? objectMapper.readValue(order.getShippingAddress(), Object.class)
                    : null;
            
            return OrderResponse.builder()
                    .id(order.getId())
                    .orderNumber(order.getOrderNumber())
                    .status(order.getStatus())
                    .paymentStatus(order.getPaymentStatus())
                    .totalAmount(order.getTotalAmount())
                    .subtotal(order.getSubtotal())
                    .taxAmount(order.getTaxAmount())
                    .shippingAmount(order.getShippingAmount())
                    .discountAmount(order.getDiscountAmount())
                    .shippingAddress((java.util.Map<String, Object>) shippingAddress)
                    .couponCode(order.getCouponCode())
                    .items(order.getItems().stream()
                            .map(item -> OrderResponse.OrderItemResponse.builder()
                                    .id(item.getId())
                                    .productVariantId(item.getProductVariant().getId())
                                    .productName(item.getProductVariant().getProduct().getName())
                                    .sku(item.getProductVariant().getSku())
                                    .qty(item.getQty())
                                    .unitPrice(item.getUnitPrice())
                                    .totalPrice(item.getTotalPrice())
                                    .build())
                            .collect(Collectors.toList()))
                    .createdAt(order.getCreatedAt())
                    .paymentIntent(paymentIntent)
                    .build();
        } catch (Exception e) {
            log.error("Error converting order to response", e);
            throw new RuntimeException("Failed to convert order", e);
        }
    }
}

