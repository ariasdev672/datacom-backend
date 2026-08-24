package co.com.datacom.domain.models.audit;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;
import java.util.Map;

@Value
@Builder
public class AuditEvent {
    public enum EntityType {
        SUPPLY_ORDER, SHIPPING_ORDER, SUPPLY_PLAN
    }

    public enum Action {
        CREATED, UPDATED, APPROVED, REJECTED, CANCELED, DELETED,
        ASSIGNED, SUPPLIER_UPDATED, RECEIVED, SATISFACTION_RECORDED,
        PURCHASE_ORDER_CREATED
    }

    String id;
    EntityType entityType;
    String entityId;
    Action action;
    String performedBy;
    String tenantId;
    Instant occurredAt;
    String summary;
    Map<String, Object> metadata;
}

