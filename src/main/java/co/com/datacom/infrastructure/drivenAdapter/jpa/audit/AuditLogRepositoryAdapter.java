package co.com.datacom.infrastructure.drivenAdapter.jpa.audit;

import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.audit.gateway.AuditLogGateway;
import co.com.datacom.infrastructure.drivenAdapter.jpa.audit.data.AuditLogData;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.time.ZoneId;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuditLogRepositoryAdapter implements AuditLogGateway {

    private final AuditLogDataRepository repository;
    private final ObjectMapper objectMapper;
    @Value("${datacom.audit.timezone:America/Bogota}")
    private String auditTimezone;

    @Override
    public void record(AuditEvent event) {
        String json = serialize(event.getMetadata());
        ZoneId zone = ZoneId
                .of(auditTimezone == null || auditTimezone.isBlank() ? ZoneId.systemDefault().getId() : auditTimezone);
        LocalDateTime localOccurredAt = event.getOccurredAt() != null
                ? LocalDateTime.ofInstant(event.getOccurredAt(), zone)
                : LocalDateTime.now(zone);
        AuditLogData data = AuditLogData.builder()
                .id(event.getId() != null ? event.getId() : UUID.randomUUID().toString())
                .entityType(event.getEntityType().name())
                .entityId(event.getEntityId())
                .action(event.getAction().name())
                .performedBy(event.getPerformedBy())
                .tenantId(event.getTenantId())
                .occurredAt(localOccurredAt)
                .summary(event.getSummary())
                .metadataJson(json)
                .build();
        repository.save(data);
    }

    @Override
    public List<AuditEvent> findByEntity(String entityType, String entityId) {
        return repository.findByEntityTypeAndEntityIdOrderByOccurredAtAsc(entityType, entityId)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    private AuditEvent toDomain(AuditLogData d) {
        ZoneId zone = ZoneId
                .of(auditTimezone == null || auditTimezone.isBlank() ? ZoneId.systemDefault().getId() : auditTimezone);
        return AuditEvent.builder()
                .id(d.getId())
                .entityType(AuditEvent.EntityType.valueOf(d.getEntityType()))
                .entityId(d.getEntityId())
                .action(AuditEvent.Action.valueOf(d.getAction()))
                .performedBy(d.getPerformedBy())
                .tenantId(d.getTenantId())
                .occurredAt(d.getOccurredAt() != null ? d.getOccurredAt().atZone(zone).toInstant() : null)
                .summary(d.getSummary())
                .metadata(deserialize(d.getMetadataJson()))
                .build();
    }

    private String serialize(Map<String, Object> m) {
        try {
            return m == null ? null : objectMapper.writeValueAsString(m);
        } catch (Exception e) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> deserialize(String json) {
        try {
            return json == null ? null : objectMapper.readValue(json, Map.class);
        } catch (Exception e) {
            return null;
        }
    }
}
