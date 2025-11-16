package com.ecommerce.payment.entity;

import com.ecommerce.common.BaseEntity;
import com.ecommerce.order.entity.Order;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;

/**
 * Transaction entity
 * Records payment transactions from payment providers (Stripe, PayPal, etc.)
 */
@Entity
@Table(name = "transactions", indexes = {
    @Index(name = "idx_transaction_order", columnList = "order_id"),
    @Index(name = "idx_transaction_provider_tx", columnList = "provider_tx_id"),
    @Index(name = "idx_transaction_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentProvider provider;
    
    @Column(name = "provider_tx_id", length = 200)
    private String providerTxId; // External transaction ID from provider
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private TransactionStatus status = TransactionStatus.PENDING;
    
    /**
     * Raw response from payment provider (JSON)
     * Useful for debugging and audit
     */
    @Column(name = "raw_response", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String rawResponse;
    
    @Column(name = "failure_reason", length = 500)
    private String failureReason;
    
    public enum PaymentProvider {
        STRIPE,
        PAYPAL,
        MANUAL // For manual adjustments by admin
    }
    
    public enum TransactionStatus {
        PENDING,
        PROCESSING,
        SUCCESS,
        FAILED,
        REFUNDED
    }
}

