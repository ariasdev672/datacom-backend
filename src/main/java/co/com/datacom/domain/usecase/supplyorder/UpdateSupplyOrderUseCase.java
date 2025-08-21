package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderFactory;
import co.com.datacom.domain.models.supplyorder.SupplyOrderOperation;
import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Caso de uso para actualizar una orden de suministro existente.
 * Este caso de uso se utiliza cuando un aprobador rechaza una orden
 * y el usuario necesita corregir aspectos de la misma.
 */
@RequiredArgsConstructor
public class UpdateSupplyOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateSupplyOrderUseCase.class);
    private final SupplyOrderRepository repository;
    private final SupplyPlanRepository supplyPlanRepository;
    private final EmailGateway emailGateway;

    /**
     * Actualiza una orden de suministro existente
     * 
     * @param supplyOrder La orden de suministro con los datos actualizados
     */
    public void execute(SupplyOrder supplyOrder) {
        log.info("Iniciando actualización de supply order: {}", supplyOrder != null ? supplyOrder.getId() : "null");

        validateSupplyOrderForUpdate(supplyOrder);

        // Verificar que la orden existe
        SupplyOrder existingOrder = repository.findById(supplyOrder.getId());
        validateOrderCanBeUpdated(existingOrder);

        // Aplicar las mismas validaciones que en la creación
        SupplyOrder validatedOrder = SupplyOrderFactory.create(supplyOrder);
        validatedOrder = setAllocatedAmountToPlanItems(validatedOrder);
        validateOrder(validatedOrder);

        // Actualizar la orden
        repository.updateSupplyOrder(validatedOrder);

        log.info("Supply order actualizada exitosamente: {}", supplyOrder.getId());

        // Enviar notificación de actualización a los aprobadores
        sendUpdateNotification(validatedOrder);
        log.info("Notificación de actualización enviada a los aprobadores");
    }

    /**
     * Valida que los datos básicos para la actualización sean correctos
     */
    private void validateSupplyOrderForUpdate(SupplyOrder supplyOrder) {
        if (supplyOrder == null) {
            throw new IllegalArgumentException("La orden de suministro no puede ser nula");
        }

        if (supplyOrder.getId() == null || supplyOrder.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden es requerido para la actualización");
        }
    }

    /**
     * Valida que la orden existente pueda ser actualizada
     */
    private void validateOrderCanBeUpdated(SupplyOrder existingOrder) {
        // Verificar que no haya aprobaciones ya realizadas
        boolean hasApprovals = existingOrder.getApprovers() != null &&
                existingOrder.getApprovers().stream()
                        .anyMatch(approver -> approver.getApprovalDate() != null);

        if (hasApprovals) {
            throw new IllegalStateException("No se puede actualizar una orden que ya tiene aprobaciones realizadas");
        }
    }

    /**
     * Calcula y asigna los montos a los items del plan
     */
    protected SupplyOrder setAllocatedAmountToPlanItems(SupplyOrder order) {
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        List<SupplyOrderPlanItem> updatedPlanItems = new ArrayList<>();

        for (SupplyOrderPlanItem planItem : order.getPlanItems()) {
            BigDecimal allocated = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, planItem.getPercentage());
            updatedPlanItems.add(planItem.toBuilder().allocatedAmount(allocated).build());
        }

        return order.toBuilder().planItems(updatedPlanItems).build();
    }

    /**
     * Ejecuta las validaciones de negocio de la orden
     */
    private void validateOrder(SupplyOrder order) {
        // Validar que el total no exceda los fondos disponibles en los planes
        for (SupplyOrderPlanItem planItem : order.getPlanItems()) {
            Optional<SupplyPlanItem> supplyPlanItemOpt = supplyPlanRepository.findItemById(planItem.getPlanItemId());

            if (supplyPlanItemOpt.isEmpty()) {
                throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
            }

            SupplyPlanItem supplyPlanItem = supplyPlanItemOpt.get();

            // Validar fondos disponibles
            BigDecimal availableFunds = supplyPlanItem.getAvailableBudget();
            if (planItem.getAllocatedAmount().compareTo(availableFunds) > 0) {
                throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
            }
        }

        // Validar porcentajes suman 100%
        BigDecimal totalPercentage = order.getPlanItems().stream()
                .map(planItem -> BigDecimal.valueOf(planItem.getPercentage()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (totalPercentage.compareTo(new BigDecimal("100.00")) != 0) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }

        // Validar que tenga el nivel de aprobación correcto según el monto
        if (!order.hasCorrectApprovers()) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Envía notificación de actualización a los aprobadores
     */
    private void sendUpdateNotification(SupplyOrder supplyOrder) {
        try {
            List<String> approverEmails = supplyOrder.getApprovers().stream()
                    .map(approver -> approver.getUserId() + "@datacom.com")
                    .toList();

            String subject = "Supply Order Actualizada - " + supplyOrder.getCode();
            String message = "La orden de suministro " + supplyOrder.getCode() +
                    " ha sido actualizada y requiere su revisión y aprobación.";

            emailGateway.sendEmail(approverEmails, subject, message);
        } catch (Exception e) {
            log.warn("Error al enviar notificación de actualización: {}", e.getMessage());
            // No fallar la operación por errores de email
        }
    }
}