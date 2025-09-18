package co.com.datacom.domain.usecase.audit;

import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.audit.gateway.AuditLogGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetAuditTrailUseCase {
    private final AuditLogGateway gateway;

    public List<AuditEvent> byEntity(AuditEvent.EntityType type, String entityId) {
        return gateway.findByEntity(type.name(), entityId);
    }
}

