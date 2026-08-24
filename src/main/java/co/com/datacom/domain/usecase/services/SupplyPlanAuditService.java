package co.com.datacom.domain.usecase.services;

import co.com.datacom.config.multitenant.TenantContext;
import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplyPlanAuditService {

    private final RecordAuditEventUseCase recordAuditEventUseCase;

    public void recordDeletion(SupplyPlan plan, String reason) {
        try {
            Map<String, Object> metadata = new HashMap<>();
            metadata.put("reason", reason);
            if (plan.getStatus() != null) {
                metadata.put("status", plan.getStatus().name());
            }
            metadata.put("totalBudget", plan.getTotalBudget());

            recordAuditEventUseCase.execute(
                    AuditEvent.builder()
                            .entityType(AuditEvent.EntityType.SUPPLY_PLAN)
                            .entityId(plan.getId())
                            .action(AuditEvent.Action.DELETED)
                            .performedBy(getCurrentUsername())
                            .tenantId(TenantContext.getCurrentTenant())
                            .occurredAt(Instant.now())
                            .summary(buildAuditSummary(plan, reason))
                            .metadata(metadata)
                            .build()
            );
        } catch (Exception e) {
            log.warn("Error al crear registro de auditoría para eliminación de plan: {}", e.getMessage(), e);
        }
    }

    private String getCurrentUsername() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated() && auth.getName() != null && !auth.getName().isBlank()) {
                return auth.getName();
            }
        } catch (Exception ignored) {
            // fallback to SYSTEM
        }
        return "SYSTEM";
    }

    private String buildAuditSummary(SupplyPlan plan, String reason) {
        return String.format(
                "Plan eliminado: ID=%s, Nombre=%s, Estado=%s, Presupuesto=%.2f, Razón=%s",
                plan.getId(),
                plan.getName(),
                plan.getStatus(),
                plan.getTotalBudget(),
                reason
        );
    }
}
