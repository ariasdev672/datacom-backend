package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import co.com.datacom.entity.User;
import co.com.datacom.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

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
            TerceroDomain terceroDomain = null;
            // TODO: Consultar la orden para obtener detalles adicionales
            SupplyOrder existingOrder = supplyOrderRepository.findById(orderId);

            // TODO: Obtener detalles del propietario de la orden para notificación
            Optional<User> ownerOpt = userRepository.findByUsername(existingOrder.getOwnerUserId());

            if(ownerOpt.isPresent()){
                User userOwner = ownerOpt.get();
                // TODO: obtener el tercero para el email
                terceroDomain = terceroDomainGateway.findById(userOwner.getTercero().getId().toString());
            }


            // TODO: Notificar al propietario de la orden sobre el rechazo (fuera del alcance actual)
            sendNotification(terceroDomain.getEmail(), existingOrder.getDescription(), approverId, rejectionReason);
            log.info("Supply order rechazada exitosamente: orderId={}, approverId={}", orderId, approverId);
        } catch (Exception e) {
            log.error("Error al rechazar supply order: orderId={}, approverId={}, error={}", orderId, approverId,
                    e.getMessage());
            throw e;
        }
    }

    private void sendNotification(String ownerEmail, String supplyOrderDescription, String userRejecting, String rejectionReason) {
        List<String> to = new ArrayList<>();
        to.add(ownerEmail);
        String message = "el usuario: " + userRejecting
                + " ha rechazado la Solicitud de Abastecimiento: "
                + supplyOrderDescription
                + " por el siguiente motivo: "
                + rejectionReason;
        emailGateway.sendEmail(to, "[Solicitud de Abastecimiento Rechazada] " + supplyOrderDescription, message);
    }
}