package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.config.multitenant.TenantContext;
import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyorder.*;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.entity.User;
import co.com.datacom.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Caso de uso para actualizar una orden de suministro existente.
 * Este caso de uso se utiliza cuando un aprobador rechaza una orden
 * y el usuario necesita corregir aspectos de la misma.
 */
public class UpdateSupplyOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateSupplyOrderUseCase.class);
    private final SupplyOrderRepository repository;
    private final SupplyPlanRepository supplyPlanRepository;
    private final ValidateBudgetUseCase validateBudgetUseCase;
    private final RecordAuditEventUseCase recordAuditEventUseCase;
    private final EmailGateway emailGateway;
    private final String approvalUrlTemplate;
    private final UsuarioRepository userRepository;

    public UpdateSupplyOrderUseCase(
            SupplyOrderRepository repository,
            SupplyPlanRepository supplyPlanRepository,
            ValidateBudgetUseCase validateBudgetUseCase,
            RecordAuditEventUseCase recordAuditEventUseCase,
            EmailGateway emailGateway,
            UsuarioRepository userRepository) {
        this.repository = repository;
        this.supplyPlanRepository = supplyPlanRepository;
        this.validateBudgetUseCase = validateBudgetUseCase;
        this.recordAuditEventUseCase = recordAuditEventUseCase;
        this.emailGateway = emailGateway;
        this.approvalUrlTemplate = "";
        this.userRepository = userRepository;
    }

    public void execute(SupplyOrder supplyOrder){
        log.info("[UseCase] Iniciando actualización de SupplyOrder: {}", supplyOrder.getId());

        // 1. Obtener orden existente (sabemos que existe por isNewSupplyOrder)
        SupplyOrder existingOrder = repository.findById(supplyOrder.getId());

        // 2. Crear orden con allocatedAmount calculados ANTES de comparar diferencias
        SupplyOrder updated = SupplyOrderFactory.update(supplyOrder);
        updated = setAllocatedAmountToPlanItems(supplyOrder);
        validateOrder(updated);

        // 3. Manejar aprobadores conservando aprobaciones existentes
        List<SupplyOrderApprover> mergedApprovers = mergeApprovers(
                existingOrder.getApprovers(),
                updated.getApprovers());

        updated = updated.toBuilder()
                .approvers(mergedApprovers)
                .state(existingOrder.getState())
                .build();

        // 4. Calcular y aplicar diferencias de presupuesto entre planItems
        ManageSupplyOrderUseCase.PlanItemDifferences differences = calculatePlanItemDifferences(
                existingOrder.getPlanItems(),
                updated.getPlanItems());
        // Devolver presupuesto de items removidos
        returnBudgetForRemovedItems(differences.getRemovedItems());
        // Aplicar cambios de items modificados y asignar presupuesto a nuevos
        processPlanItemChanges(differences);

        // 5. Guardar orden actualizada
        repository.updateSupplyOrder(updated);
        log.info("[UseCase] SupplyOrder actualizada exitosamente: {}", supplyOrder.getId());
        Optional<User> approverOpt = userRepository.findByUsername(updated.getOwnerUserId());
        String approverName = "";
        if(approverOpt.isPresent()){
            approverName = approverOpt.map(User::getNombreTercero)
                    .filter(name -> name != null && !name.isBlank())
                    .orElse(updated.getOwnerUserId());
        }
        log.info("[UseCase] Usuario propietario de la orden encontrado: {}", approverName);
        // Auditoría actualización
        try {
            if (recordAuditEventUseCase != null) {
                java.util.Map<String, Object> metadata = new java.util.HashMap<>();
                if (updated.getState() != null) {
                    metadata.put("state", updated.getState().name());
                }
                if (updated.getCode() != null && !updated.getCode().isBlank()) {
                    metadata.put("orderCode", updated.getCode());
                }
                recordAuditEventUseCase.execute(
                        AuditEvent.builder()
                                .entityType(AuditEvent.EntityType.SUPPLY_ORDER)
                                .entityId(updated.getId())
                                .action(AuditEvent.Action.UPDATED)
                                .performedBy(approverName)
                                .tenantId(TenantContext.getCurrentTenant())
                                .occurredAt(java.time.Instant.now())
                                .summary("Actualización de supply order "
                                        + (updated.getCode() == null ? updated.getId() : updated.getCode()))
                                .metadata(metadata)
                                .build());
            }
        } catch (Exception e) {
            log.warn("[UseCase] error al registrar auditoría de actualización de orden", e);
        }

        // 9. Enviar correo solo a aprobadores nuevos
        sendMessageToNewApprovers(updated, existingOrder);
        log.info("[UseCase] Email enviado a nuevos aprobadores");
    }


    protected SupplyOrder setAllocatedAmountToPlanItems(SupplyOrder order) {
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        List<SupplyOrderPlanItem> updatedPlanItems = new ArrayList<>();
        for (SupplyOrderPlanItem planItem : order.getPlanItems()) {
            BigDecimal allocated = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, planItem.getPercentage());
            updatedPlanItems.add(planItem.toBuilder().allocatedAmount(allocated).build());
        }
        return order.toBuilder().planItems(updatedPlanItems).build();
    }

    private void validateOrder(SupplyOrder order) {
        List<SupplyOrderPlanItem> planItems = order.getPlanItems();
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        Calendar deliveryDate = order.getShippingAddress().getDeliveryDate();
        validateBudgetUseCase.validate(orderTotal, planItems, deliveryDate);
        log.info(" [UseCase] Orden validada correctamente!.");
    }

    /**
     * Combina aprobadores existentes con nuevos, conservando aprobaciones ya
     * realizadas
     */
    private List<SupplyOrderApprover> mergeApprovers(
            List<SupplyOrderApprover> existingApprovers,
            List<SupplyOrderApprover> newApprovers) {

        List<SupplyOrderApprover> mergedApprovers = new ArrayList<>();

        // Conservar solo aprobadores existentes que ya decidieron (aprobaron o
        // rechazaron)
        for (SupplyOrderApprover existing : existingApprovers) {
            if (existing.getApprovalDate() != null) {
                // Ya aprobó/rechazó, mantener estado independientemente de si viene en
                // newApprovers
                mergedApprovers.add(existing);
                log.debug("Conservando aprobación existente de: {}", existing.getUserId());
            } else {
                // Pendiente: solo conservar si viene en la actualización
                if (isExistingApprover(existing, newApprovers)) {
                    mergedApprovers.add(existing);
                    log.debug("Conservando aprobador pendiente que viene en actualización: {}", existing.getUserId());
                } else {
                    log.debug("Eliminando aprobador pendiente que no viene en actualización: {}", existing.getUserId());
                }
            }
        }

        // Agregar nuevos aprobadores (que no existían antes)
        for (SupplyOrderApprover newApprover : newApprovers) {
            if (!isExistingApprover(newApprover, existingApprovers)) {
                mergedApprovers.add(newApprover);
                log.debug("Agregando nuevo aprobador: {}", newApprover.getUserId());
            }
        }

        return mergedApprovers;
    }

    /**
     * Calcula las diferencias entre los planItems antiguos y nuevos
     */
    private ManageSupplyOrderUseCase.PlanItemDifferences calculatePlanItemDifferences(
            List<SupplyOrderPlanItem> oldItems,
            List<SupplyOrderPlanItem> newItems) {

        List<SupplyOrderPlanItem> removedItems = new ArrayList<>();
        List<SupplyOrderPlanItem> addedItems = new ArrayList<>();
        List<ManageSupplyOrderUseCase.PlanItemChange> modifiedItems = new ArrayList<>();

        // Encontrar items removidos
        for (SupplyOrderPlanItem oldItem : oldItems) {
            boolean existsInNew = newItems.stream()
                    .anyMatch(newItem -> newItem.getPlanItemId().equals(oldItem.getPlanItemId()));
            if (!existsInNew) {
                removedItems.add(oldItem);
            }
        }

        // Encontrar items nuevos y modificados
        for (SupplyOrderPlanItem newItem : newItems) {
            Optional<SupplyOrderPlanItem> oldItemOpt = oldItems.stream()
                    .filter(oldItem -> oldItem.getPlanItemId().equals(newItem.getPlanItemId()))
                    .findFirst();

            if (oldItemOpt.isEmpty()) {
                // Item nuevo
                addedItems.add(newItem);
            } else {
                // Item existente, verificar si cambió el porcentaje
                SupplyOrderPlanItem oldItem = oldItemOpt.get();
                boolean hasChanges = false;

                // Verificar cambios en porcentaje
                if (oldItem.getPercentage() != newItem.getPercentage()) {
                    hasChanges = true;
                }
                // Verificar cambios en monto asignado (con validación null)
                BigDecimal oldAmount = oldItem.getAllocatedAmount();
                BigDecimal newAmount = newItem.getAllocatedAmount();
                if ((oldAmount == null && newAmount != null) ||
                        (oldAmount != null && newAmount == null) ||
                        (oldAmount != null && newAmount != null && oldAmount.compareTo(newAmount) != 0)) {
                    hasChanges = true;
                }
                if (hasChanges) {
                    // Calcular diferencia manejando valores null
                    BigDecimal amountDifference;
                    if (oldAmount == null && newAmount == null) {
                        amountDifference = BigDecimal.ZERO;
                    } else if (oldAmount == null) {
                        amountDifference = newAmount;
                    } else if (newAmount == null) { // TODO: Revisión de lógica newAmount posiblemente es null
                        amountDifference = oldAmount.negate();
                    } else {
                        amountDifference = newAmount.subtract(oldAmount);
                    }
                    modifiedItems.add(new ManageSupplyOrderUseCase.PlanItemChange(oldItem, newItem, amountDifference));
                }
            }
        }
        return new ManageSupplyOrderUseCase.PlanItemDifferences(removedItems, addedItems, modifiedItems);
    }

    /**
     * Devuelve el presupuesto de los planItems removidos
     */
    private void returnBudgetForRemovedItems(List<SupplyOrderPlanItem> removedItems) {
        for (SupplyOrderPlanItem item : removedItems) {
            // Usar cantidad NEGATIVA para restar del presupuesto usado
            BigDecimal negativeAmount = item.getAllocatedAmount().negate();
            supplyPlanRepository.updateItemUsedBudget(item.getPlanItemId(), negativeAmount);
            log.info("Presupuesto devuelto para planItem {}: {}", item.getPlanItemId(), item.getAllocatedAmount());
        }
    }

    /**
     * Procesa todos los cambios de planItems de manera unificada
     */
    private void processPlanItemChanges(ManageSupplyOrderUseCase.PlanItemDifferences differences) {
        // 2. Aplicar diferencias de items modificados
        applyModifiedItemsChanges(differences.getModifiedItems());

        // 3. Descontar presupuesto de items nuevos
        allocateBudgetForNewItems(differences.getAddedItems());
    }

    /**
     * Aplica las diferencias de presupuesto para items modificados
     */
    private void applyModifiedItemsChanges(List<ManageSupplyOrderUseCase.PlanItemChange> modifiedItems) {
        for (ManageSupplyOrderUseCase.PlanItemChange change : modifiedItems) {
            // Aplicar solo la diferencia (puede ser positiva o negativa)
            supplyPlanRepository.updateItemUsedBudget(
                    change.getNewItem().getPlanItemId(),
                    change.getAmountDifference());
            log.info("Presupuesto actualizado para planItem modificado {}: diferencia {}",
                    change.getNewItem().getPlanItemId(),
                    change.getAmountDifference());
        }
    }

    /**
     * Descuenta presupuesto para items nuevos
     */
    private void allocateBudgetForNewItems(List<SupplyOrderPlanItem> newItems) {
        for (SupplyOrderPlanItem item : newItems) {
            supplyPlanRepository.updateItemUsedBudget(item.getPlanItemId(), item.getAllocatedAmount());
            log.info("Presupuesto asignado para nuevo planItem {}: {}",
                    item.getPlanItemId(),
                    item.getAllocatedAmount());
        }
    }

    /**
     * Envía correo solo a los aprobadores nuevos
     */
    private void sendMessageToNewApprovers(SupplyOrder updatedOrder, SupplyOrder existingOrder) {
        List<SupplyOrderApprover> newApprovers = getNewApprovers(updatedOrder, existingOrder);

        if (newApprovers.isEmpty()) {
            log.info("No hay nuevos aprobadores, no se envía correo");
            return;
        }

        List<String> emailApprovals = newApprovers.stream()
                .map(SupplyOrderApprover::getEmail)
                .collect(Collectors.toList());

        String link = buildApprovalLink(updatedOrder.getId());
        String base = "el usuario: " + updatedOrder.getOwnerUserId()
                + " te ha agregado como aprobador en la Solicitud de Abastecimiento ACTUALIZADA: "
                + updatedOrder.getDescription();
        String message = link.isBlank()
                ? base + ", ingresa al sistema para aprobarla o para solicitar más información."
                : base + ".<br/>Ingresa al sistema para aprobarla o solicitar más información: "
                + "<a href=\"" + link + "\">Abrir solicitud</a>.";

        emailGateway.sendEmail(emailApprovals, "Solicitud de Abastecimiento Actualizada No. " + updatedOrder.getId(),
                message);
        log.info("Correo enviado a {} nuevos aprobadores", newApprovers.size());
    }

    private String buildApprovalLink(String orderId) {
        try {
            if (approvalUrlTemplate == null || approvalUrlTemplate.isBlank()) {
                return "";
            }
            // return approvalUrlTemplate.replace("{id}", orderId);
            return approvalUrlTemplate;
        } catch (Exception e) {
            log.warn("No se pudo construir el link de aprobación para la orden {}: {}", orderId, e.getMessage());
            return "";
        }
    }

    /**
     * Verifica si un aprobador ya existe en la lista
     */
    private boolean isExistingApprover(SupplyOrderApprover newApprover, List<SupplyOrderApprover> existingApprovers) {
        return existingApprovers.stream()
                .anyMatch(existing -> existing.getUserId().equals(newApprover.getUserId()) &&
                        existing.getUserPosition().equals(newApprover.getUserPosition()));
    }

    /**
     * Obtiene los nuevos aprobadores para enviarles correo
     */
    private List<SupplyOrderApprover> getNewApprovers(SupplyOrder newOrder, SupplyOrder existingOrder) {
        return newOrder.getApprovers().stream()
                .filter(newApprover -> !isExistingApprover(newApprover, existingOrder.getApprovers()))
                .collect(Collectors.toList());
    }

}