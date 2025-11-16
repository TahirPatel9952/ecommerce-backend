package com.ecommerce.notification.entity;

import com.ecommerce.common.BaseEntity;
import com.ecommerce.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * Notification entity
 * Stores in-app notifications for users (especially admin)
 * 
 * Payload JSON structure varies by type:
 * - NEW_ORDER: {"orderId": 123, "orderNumber": "ORD-2024-001234", "amount": 150.00}
 * - PAYMENT_FAILED: {"orderId": 123, "transactionId": 456, "reason": "Insufficient funds"}
 * - LOW_STOCK: {"productVariantId": 789, "sku": "BAG-001-BLUE", "currentStock": 5}
 * - REFUND_REQUEST: {"orderId": 123, "amount": 150.00, "reason": "Customer request"}
 */
@Entity
@Table(name = "notifications", indexes = {
    @Index(name = "idx_notification_user", columnList = "user_id"),
    @Index(name = "idx_notification_read", columnList = "read"),
    @Index(name = "idx_notification_type", columnList = "type")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private NotificationType type;
    
    @Column(nullable = false, length = 200)
    private String title;
    
    @Column(length = 1000)
    private String message;
    
    /**
     * JSON payload with additional data
     */
    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String payload;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean read = false;
    
    public enum NotificationType {
        NEW_ORDER,
        PAYMENT_RECEIVED,
        PAYMENT_FAILED,
        ORDER_SHIPPED,
        ORDER_DELIVERED,
        LOW_STOCK,
        REFUND_REQUEST,
        REFUND_PROCESSED,
        WHOLESALER_APPROVAL_REQUEST,
        SYSTEM_ALERT
    }
}

