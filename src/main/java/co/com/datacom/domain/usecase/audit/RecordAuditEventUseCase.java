package co.com.datacom.domain.usecase.audit;

import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.audit.gateway.AuditLogGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RecordAuditEventUseCase {
    private final AuditLogGateway gateway;

    public void execute(AuditEvent event) {
        gateway.record(event);
    }
}

