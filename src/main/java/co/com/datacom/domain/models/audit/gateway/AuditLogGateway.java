package co.com.datacom.domain.models.audit.gateway;

import co.com.datacom.domain.models.audit.AuditEvent;

import java.util.List;

public interface AuditLogGateway {
    void record(AuditEvent event);

    List<AuditEvent> findByEntity(String entityType, String entityId);
}

