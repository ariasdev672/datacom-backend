package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.config.multitenant.TenantContext;
import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderApprover;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.entity.User;
import co.com.datacom.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
public class ReactivateSupplyOrderUseCase {
    private final SupplyOrderRepository supplyOrderRepository;
    private final UsuarioRepository userRepository;
    private final EmailGateway emailGateway;
    private final RecordAuditEventUseCase recordAuditEventUseCase;

    public void execute(String orderId, String approverId, String reactivatedByUserId, String note) {
        log.info("Reactivando supply order: orderId={}, approverId={}, by={}", orderId, approverId,
                reactivatedByUserId);

        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("El ID de la orden es requerido");
        }
        if (approverId == null || approverId.isBlank()) {
            throw new IllegalArgumentException("El ID del aprobador es requerido");
        }

        SupplyOrder existingOrder = supplyOrderRepository.findById(orderId);
        if (existingOrder == null) {
            throw new IllegalArgumentException("Supply order no encontrada");
        }
        if (existingOrder.getState() == SupplyOrder.SupplyOrderState.CANCELED) {
            throw new IllegalStateException("No es posible reactivar una orden cancelada");
        }

        // validar que el approverId exista en la orden
        Optional<SupplyOrderApprover> approverOpt = existingOrder.getApprovers() == null ? Optional.empty()
                : existingOrder.getApprovers().stream().filter(a -> a.getId().equals(approverId)).findFirst();
        if (approverOpt.isEmpty()) {
            throw new IllegalArgumentException("El aprobador indicado no pertenece a la orden");
        }

        // persistir reactivación
        supplyOrderRepository.reactivateForApprover(orderId, approverId, new Date());

        // notificar al aprobador que rechazó
        String approverEmail = approverOpt.get().getEmail();
        sendNotificationToApprover(approverEmail, existingOrder, note);

        // auditoría
        String performer = resolvePerformerName(reactivatedByUserId);
        recordAuditEventUseCase.execute(
                AuditEvent.builder()
                        .entityType(AuditEvent.EntityType.SUPPLY_ORDER)
                        .entityId(orderId)
                        .action(AuditEvent.Action.UPDATED)
                        .performedBy(performer)
                        .tenantId(TenantContext.getCurrentTenant())
                        .occurredAt(Instant.now())
                        .summary("Reactivación de supply order " + existingOrder.getCode())
                        .metadata(java.util.Map.of(
                                "orderCode", existingOrder.getCode(),
                                "reactivatedForApproverId", approverId,
                                "note", note == null ? "" : note))
                        .build());
    }

    private String resolvePerformerName(String userId) {
        if (userId == null || userId.isBlank()) {
            return "system";
        }
        Optional<User> userOpt = userRepository.findByUsername(userId);
        return userOpt.map(User::getNombreTercero).filter(n -> n != null && !n.isBlank()).orElse(userId);
    }

    private void sendNotificationToApprover(String approverEmail, SupplyOrder order, String note) {
        if (approverEmail == null || approverEmail.isBlank()) {
            log.warn("No se envía notificación: el aprobador no tiene email");
            return;
        }
        List<String> to = new ArrayList<>();
        to.add(approverEmail);
        String code = order.getCode() == null ? "" : order.getCode();
        String description = order.getDescription() == null ? "" : order.getDescription();
        String subject = "[Solicitud de Abastecimiento Reactivada] "
                + (code.isBlank() ? description : (code + " - " + description));
        String body = "Se ha reactivado la Solicitud de Abastecimiento "
                + (code.isBlank() ? description : (code + " - " + description))
                + ". \nPor favor, revisa nuevamente la orden."
                + (note == null || note.isBlank() ? "" : ("\nNota: " + note));
        emailGateway.sendEmail(to, subject, body);
    }
}
