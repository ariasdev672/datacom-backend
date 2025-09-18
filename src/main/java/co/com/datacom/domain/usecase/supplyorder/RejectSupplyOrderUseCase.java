package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderApprover;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.config.multitenant.TenantContext;
import co.com.datacom.entity.User;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderApproverData;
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
public class RejectSupplyOrderUseCase {
    private final SupplyOrderRepository supplyOrderRepository;
    private final UsuarioRepository userRepository;
    private final TerceroDomainGateway terceroDomainGateway;
    private final EmailGateway emailGateway;
    private final RecordAuditEventUseCase recordAuditEventUseCase;

    public void execute(String orderId, String approverId, String rejectionReason) {
        log.info("Ejecutando rechazo de supply order: orderId={}, approverId={}", orderId, approverId);

        // Validar parámetros de entrada
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden es requerido");
        }
        if (approverId == null || approverId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del aprobador es requerido");
        }
        if (rejectionReason == null || rejectionReason.trim().isEmpty()) {
            throw new IllegalArgumentException("El motivo del rechazo es requerido");
        }
        if (rejectionReason.length() > 500) {
            throw new IllegalArgumentException("El motivo del rechazo no puede exceder 500 caracteres");
        }

        try {
            // Rechazar la solicitud (approved=false, rejectionReason=provided)
            supplyOrderRepository.updateSupplyOrderApprover(orderId, approverId, false, new Date(),
                    rejectionReason.trim());

            SupplyOrder existingOrder = supplyOrderRepository.findById(orderId);
            String orderCode = existingOrder.getCode();

            // Obtener email del propietario a través del Tercero asociado al usuario
            Optional<User> ownerOpt = userRepository.findByUsername(existingOrder.getOwnerUserId());
            String ownerEmail = null;
            if (ownerOpt.isPresent()) {
                User userOwner = ownerOpt.get();
                String terceroId = (userOwner.getTercero() != null && userOwner.getTercero().getId() != null)
                        ? userOwner.getTercero().getId().toString()
                        : null;
                if (terceroId != null) {
                    TerceroDomain tercero = terceroDomainGateway.findById(terceroId);
                    ownerEmail = (tercero != null) ? tercero.getEmail() : null;
                }
            }

            // Obtener nombre del aprobador (si existe); si no, usar el identificador
            // Buscar el aprobador específico
            Optional<SupplyOrderApprover> approverUserOpt = existingOrder.getApprovers().stream()
                    .filter(approver -> approver.getId().equals(approverId))
                    .findFirst();
            Optional<User> approverOpt = null;
            String approverName = "";
            if(approverUserOpt.isPresent()){
                approverOpt = userRepository.findByUsername(approverUserOpt.get().getUserId());
                approverName = approverOpt.map(User::getNombreTercero)
                        .filter(name -> name != null && !name.isBlank())
                        .orElse(approverId);
            }


            // Notificar al propietario de la orden sobre el rechazo
            sendNotification(ownerEmail,
                    existingOrder.getDescription(),
                    orderCode,
                    approverName,
                    rejectionReason.trim());
            log.info("Supply order rechazada exitosamente: orderId={}, approverId={}", orderId, approverId);

            // Registrar evento de auditoría
            recordAuditEventUseCase.execute(
                    AuditEvent.builder()
                            .entityType(AuditEvent.EntityType.SUPPLY_ORDER)
                            .entityId(orderId)
                            .action(AuditEvent.Action.REJECTED)
                            .performedBy(approverName)
                            .tenantId(TenantContext.getCurrentTenant())
                            .occurredAt(Instant.now())
                            .summary("Rechazo de supply order " + orderCode)
                            .metadata(java.util.Map.of("orderCode", orderCode, "reason", rejectionReason))
                            .build());
        } catch (Exception e) {
            log.error("Error al rechazar supply order: orderId={}, approverId={}, error={}", orderId, approverId,
                    e.getMessage());
            throw e;
        }
    }

    private void sendNotification(String ownerEmail, String supplyOrderDescription, String supplyOrderCode,
            String approverName,
            String rejectionReason) {
        if (ownerEmail == null || ownerEmail.isBlank()) {
            log.warn("No se envía notificación: el propietario no tiene email configurado");
            return;
        }
        List<String> to = new ArrayList<>();
        to.add(ownerEmail);
        String description = (supplyOrderDescription == null || supplyOrderDescription.isBlank()) ? ""
                : supplyOrderDescription;
        String code = (supplyOrderCode == null || supplyOrderCode.isBlank()) ? "" : supplyOrderCode;
        String message = "el usuario: " + approverName
                + " ha rechazado la Solicitud de Abastecimiento: "
                + (code.isBlank() ? description : (code + " - " + description))
                + " por el siguiente motivo: "
                + rejectionReason;
        String subject = "[Solicitud de Abastecimiento Rechazada]"
                + (code.isBlank() ? description : (code + " - " + description));
        emailGateway.sendEmail(to, subject, message);
    }
}