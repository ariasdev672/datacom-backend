package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.config.multitenant.TenantContext;
import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderStatus;
import co.com.datacom.domain.models.supplyorder.SupplyOrderStatusCalculator;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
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
public class AssignSupplyOrderUseCase {
    private final SupplyOrderRepository repository;
    private final UsuarioRepository userRepository;
    private final TerceroDomainGateway terceroDomainGateway;
    private final EmailGateway emailGateway;
    private final RecordAuditEventUseCase recordAuditEventUseCase;

    public void execute(String orderId, String assigneeUserId) {
        if (orderId == null || orderId.isBlank())
            throw new IllegalArgumentException("orderId requerido");
        if (assigneeUserId == null || assigneeUserId.isBlank())
            throw new IllegalArgumentException("assigneeUserId requerido");

        SupplyOrder order = repository.findById(orderId);
        SupplyOrderStatus approvalStatus = SupplyOrderStatusCalculator.calculateStatus(order.getApprovers());
        if (approvalStatus != SupplyOrderStatus.APPROVED) {
            throw new IllegalStateException("La orden debe estar aprobada para asignarse");
        }
        repository.assignProcurement(orderId, assigneeUserId, new Date());
        Optional<User> ownerOpt = userRepository.findByUsername(assigneeUserId);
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

        // Notificar al propietario de la orden sobre la aprobación
        sendNotification(ownerEmail,
                order.getDescription(),
                order.getCode());
        log.info("Orden {} asignada a {}", orderId, assigneeUserId);
        // Registrar evento de auditoría
        recordAuditEventUseCase.execute(
                AuditEvent.builder()
                        .entityType(AuditEvent.EntityType.SUPPLY_ORDER)
                        .entityId(orderId)
                        .action(AuditEvent.Action.ASSIGNED)
                        .performedBy("Asignada a: " + assigneeUserId)
                        .tenantId(TenantContext.getCurrentTenant())
                        .occurredAt(Instant.now())
                        .summary("Asignación de supply order " + order.getCode())
                        .metadata(java.util.Map.of("orderCode", order.getCode()))
                        .build());
    }

    private void sendNotification(String ownerEmail, String supplyOrderDescription, String supplyOrderCode) {
        if (ownerEmail == null || ownerEmail.isBlank()) {
            log.warn("No se envía notificación de aprobación: el propietario no tiene email configurado");
            return;
        }
        List<String> to = new ArrayList<>();
        to.add(ownerEmail);
        String description = (supplyOrderDescription == null || supplyOrderDescription.isBlank()) ? ""
                : supplyOrderDescription;
        String code = (supplyOrderCode == null || supplyOrderCode.isBlank()) ? "" : supplyOrderCode;
        String subject = "[Solicitud de Abastecimiento Asignada] "
                + (code.isBlank() ? description : (code + " - " + description));
        String message = "Hola apreciado usuario!. Se te ha asignado la solicitud de contratación: "
                + (code.isBlank() ? description : (code + " - " + description));
        emailGateway.sendEmail(to, subject, message);
    }
}
