package com.ecommerce.audit.entity;

import com.ecommerce.common.BaseEntity;
import com.ecommerce.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * Audit log entity
 * Tracks all important actions in the system for compliance and debugging
 */
@Entity
@Table(name = "audit_logs", indexes = {
    @Index(name = "idx_audit_entity", columnList = "entity,entity_id"),
    @Index(name = "idx_audit_user", columnList = "user_id"),
    @Index(name = "idx_audit_action", columnList = "action"),
    @Index(name = "idx_audit_created", columnList = "created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user; // Nullable for system actions
    
    @Column(nullable = false, length = 50)
    private String entity; // e.g., "Product", "Order", "User"
    
    @Column(name = "entity_id")
    private Long entityId;
    
    @Column(nullable = false, length = 50)
    private String action; // e.g., "CREATE", "UPDATE", "DELETE", "APPROVE"
    
    /**
     * JSON data with before/after values or additional context
     */
    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String data;
    
    @Column(length = 500)
    private String description;
    
    @Column(length = 50)
    private String ipAddress;
}

