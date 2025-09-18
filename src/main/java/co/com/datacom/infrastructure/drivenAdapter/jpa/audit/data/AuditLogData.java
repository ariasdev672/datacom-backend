package co.com.datacom.infrastructure.drivenAdapter.jpa.audit.data;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLogData {
    @Id
    @Column(length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "entity_type", nullable = false, length = 30)
    private String entityType;

    @Column(name = "entity_id", nullable = false, length = 64)
    private String entityId;

    @Column(name = "action", nullable = false, length = 40)
    private String action;

    @Column(name = "performed_by", length = 64)
    private String performedBy;

    @Column(name = "tenant_id", length = 64)
    private String tenantId;

    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occurredAt;

    @Column(name = "summary", length = 255)
    private String summary;

    @Lob
    @Column(name = "metadata_json")
    private String metadataJson;
}
