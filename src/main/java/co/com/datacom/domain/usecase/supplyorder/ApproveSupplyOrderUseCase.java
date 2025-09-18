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
public class ApproveSupplyOrderUseCase {
    private final SupplyOrderRepository supplyOrderRepository;
    private final UsuarioRepository userRepository;
    private final TerceroDomainGateway terceroDomainGateway;
    private final EmailGateway emailGateway;
    private final RecordAuditEventUseCase recordAuditEventUseCase;

    public void execute(String orderId, String approverId) {
        log.info("Ejecutando aprobación de supply order: orderId={}, approverId={}", orderId, approverId);

        // Validar parámetros de entrada
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden es requerido");
        }
        if (approverId == null || approverId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del aprobador es requerido");
        }

        try {
            // Aprobar la solicitud (approved=true, rejectionReason=null)
            supplyOrderRepository.updateSupplyOrderApprover(orderId, approverId, true, new Date(), null);

            // Obtener detalles de la orden y del owner para enviar notificación
            SupplyOrder existingOrder = supplyOrderRepository.findById(orderId);
            String orderCode = existingOrder.getCode();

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

            // Obtener nombre del aprobador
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

            // Notificar al propietario de la orden sobre la aprobación
            sendNotification(ownerEmail,
                    existingOrder.getDescription(),
                    orderCode,
                    approverName);

            log.info("Supply order aprobada exitosamente: orderId={}, approverId={}", orderId, approverId);

            // Registrar evento de auditoría
            recordAuditEventUseCase.execute(
                    AuditEvent.builder()
                            .entityType(AuditEvent.EntityType.SUPPLY_ORDER)
                            .entityId(orderId)
                            .action(AuditEvent.Action.APPROVED)
                            .performedBy(approverName)
                            .tenantId(TenantContext.getCurrentTenant())
                            .occurredAt(Instant.now())
                            .summary("Aprobación de supply order " + orderCode)
                            .metadata(java.util.Map.of("orderCode", orderCode))
                            .build());
        } catch (Exception e) {
            log.error("Error al aprobar supply order: orderId={}, approverId={}, error={}", orderId, approverId,
                    e.getMessage());
            throw e;
        }
    }

    private void sendNotification(String ownerEmail, String supplyOrderDescription, String supplyOrderCode,
            String approverName) {
        if (ownerEmail == null || ownerEmail.isBlank()) {
            log.warn("No se envía notificación de aprobación: el propietario no tiene email configurado");
            return;
        }
        List<String> to = new ArrayList<>();
        to.add(ownerEmail);
        String description = (supplyOrderDescription == null || supplyOrderDescription.isBlank()) ? ""
                : supplyOrderDescription;
        String code = (supplyOrderCode == null || supplyOrderCode.isBlank()) ? "" : supplyOrderCode;
        String subject = "[Solicitud de Abastecimiento Aprobada] "
                + (code.isBlank() ? description : (code + " - " + description));
        String message = "el usuario: " + approverName
                + " ha aprobado la Solicitud de Abastecimiento: "
                + (code.isBlank() ? description : (code + " - " + description));
        emailGateway.sendEmail(to, subject, message);
    }
}