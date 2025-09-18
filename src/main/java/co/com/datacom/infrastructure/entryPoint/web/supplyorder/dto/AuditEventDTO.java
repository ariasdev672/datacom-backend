package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import co.com.datacom.domain.models.audit.AuditEvent;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.Map;

@Data
@Builder
public class AuditEventDTO {
    private String id;
    private String action;
    private String summary;
    private String performedBy;
    private String tenantId;
    private Instant occurredAt;
    private Map<String, Object> metadata;

    public static AuditEventDTO from(AuditEvent e) {
        return AuditEventDTO.builder()
                .id(e.getId())
                .action(e.getAction().name())
                .summary(e.getSummary())
                .performedBy(e.getPerformedBy())
                .tenantId(e.getTenantId())
                .occurredAt(e.getOccurredAt())
                .metadata(e.getMetadata())
                .build();
    }
}

