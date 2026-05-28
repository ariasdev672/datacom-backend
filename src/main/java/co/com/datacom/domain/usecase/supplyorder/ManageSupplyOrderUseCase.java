package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderApprover;
import co.com.datacom.domain.models.supplyorder.SupplyOrderFactory;
import co.com.datacom.domain.models.supplyorder.SupplyOrderOperation;
import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.config.multitenant.TenantContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ManageSupplyOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(ManageSupplyOrderUseCase.class);
    private final SupplyOrderRepository repository;
    private final SupplyPlanRepository supplyPlanRepository;
    private final EmailGateway emailGateway;
    private final String approvalUrlTemplate;

    private final ValidateBudgetUseCase validateBudgetUseCase;
    private final RecordAuditEventUseCase recordAuditEventUseCase;

    public ManageSupplyOrderUseCase(
            SupplyOrderRepository repository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway) {
        this.repository = repository;
        this.supplyPlanRepository = supplyPlanRepository;
        this.emailGateway = emailGateway;
        this.approvalUrlTemplate = "";
        this.validateBudgetUseCase = new ValidateBudgetUseCase(supplyPlanRepository);
        this.recordAuditEventUseCase = null; // optional in legacy usage
    }

    public ManageSupplyOrderUseCase(
            SupplyOrderRepository repository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway,
            ValidateBudgetUseCase validateBudgetUseCase,
            RecordAuditEventUseCase recordAuditEventUseCase) {
        this.repository = repository;
        this.supplyPlanRepository = supplyPlanRepository;
        this.emailGateway = emailGateway;
        this.approvalUrlTemplate = "";
        this.validateBudgetUseCase = validateBudgetUseCase;
        this.recordAuditEventUseCase = recordAuditEventUseCase;
    }

    public ManageSupplyOrderUseCase(
            SupplyOrderRepository repository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway,
            String approvalUrlTemplate,
            ValidateBudgetUseCase validateBudgetUseCase,
            RecordAuditEventUseCase recordAuditEventUseCase) {
        this.repository = repository;
        this.supplyPlanRepository = supplyPlanRepository;
        this.emailGateway = emailGateway;
        this.approvalUrlTemplate = approvalUrlTemplate == null ? "" : approvalUrlTemplate;
        this.validateBudgetUseCase = validateBudgetUseCase;
        this.recordAuditEventUseCase = recordAuditEventUseCase;
    }

    /**
     * Método público principal que determina si crear o actualizar una SupplyOrder
     */
    public void manage(SupplyOrder supplyOrder) throws Exception {
        log.info("Gestionando SupplyOrder: {}", supplyOrder.getId());

        if (isNewSupplyOrder(supplyOrder)) {
            log.info("Procesando como nueva SupplyOrder: {}", supplyOrder.getId());
            createSupplyOrder(supplyOrder);
        } else {
            log.info("Procesando como actualización de SupplyOrder: {}", supplyOrder.getId());
            updateSupplyOrder(supplyOrder);
        }
    }

    /**
     * Método público para mantener compatibilidad con tests existentes
     */
    public void create(SupplyOrder supplyOrder) throws Exception {
        createSupplyOrder(supplyOrder);
    }

    /**
     * Determina si la SupplyOrder es nueva consultando la base de datos
     */
    private boolean isNewSupplyOrder(SupplyOrder supplyOrder) {
        try {
            repository.findById(supplyOrder.getId());
            // Si llega aquí, significa que existe en BD
            log.debug("SupplyOrder {} encontrada en BD - es actualización", supplyOrder.getId());
            return false;
        } catch (IllegalArgumentException e) {
            // El repository lanza IllegalArgumentException cuando no encuentra la orden
            log.debug("SupplyOrder {} no encontrada en BD - es nueva", supplyOrder.getId());
            return true;
        } catch (Exception e) {
            // Cualquier otro error lo logueamos y asumimos que es nueva por seguridad
            log.warn("Error al verificar existencia de SupplyOrder {}: {}", supplyOrder.getId(), e.getMessage());
            return true;
        }
    }

    /**
     * Lógica privada para crear una nueva SupplyOrder
     */
    private void createSupplyOrder(SupplyOrder supplyOrder) throws Exception {
        log.info("Validando nueva solicitud de abastecimiento");
        SupplyOrder order = SupplyOrderFactory.create(supplyOrder);
        // Asignar allocatedAmount (Monto asignado a cada plan dentro de la orden) a planItems basado en porcentaje y total de orden
        order = setAllocatedAmountToPlanItems(order);
        validateOrder(order);
        repository.createSupplyOrder(order);
        log.info("Orden de suministro creada con éxito: {}", order.getId());
        // Auditoría creación
        try {
            if (recordAuditEventUseCase != null) {
                java.util.Map<String, Object> metadata = new java.util.HashMap<>();
                if (order.getCode() != null && !order.getCode().isBlank()) {
                    metadata.put("orderCode", order.getCode());
                }
                if (order.getState() != null) {
                    metadata.put("state", order.getState().name());
                }
                recordAuditEventUseCase.execute( // TODO: Revisar que al guardar la orden por primera vez, el usuario del evento es el username del ownerUserId, debería ser el nombre completo traido desde tercero
                        AuditEvent.builder()
                                .entityType(AuditEvent.EntityType.SUPPLY_ORDER)
                                .entityId(order.getId())
                                .action(AuditEvent.Action.CREATED)
                                .performedBy(order.getOwnerUserId())
                                .tenantId(TenantContext.getCurrentTenant())
                                .occurredAt(java.time.Instant.now())
                                .summary("Creación de supply order "
                                        + (order.getCode() == null ? order.getId() : order.getCode()))
                                .metadata(metadata)
                                .build());
            }
        } catch (Exception e) {
            log.warn("error al registrar auditoría de creación de orden", e);
        }
        sendMessageToAllApprovers(order);
        log.info("Email enviado a los aprobadores");
    }

    /**
     * Lógica privada para actualizar una SupplyOrder existente
     */

    private void updateSupplyOrder(SupplyOrder supplyOrder) {
        log.info("Iniciando actualización de SupplyOrder: {}", supplyOrder.getId());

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
        PlanItemDifferences differences = calculatePlanItemDifferences(
                existingOrder.getPlanItems(),
                updated.getPlanItems());
        // Devolver presupuesto de items removidos
        returnBudgetForRemovedItems(differences.getRemovedItems());
        // Aplicar cambios de items modificados y asignar presupuesto a nuevos
        processPlanItemChanges(differences);

        // 5. Guardar orden actualizada
        repository.updateSupplyOrder(updated);
        log.info("SupplyOrder actualizada exitosamente: {}", supplyOrder.getId());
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
                                .performedBy(updated.getOwnerUserId())
                                .tenantId(TenantContext.getCurrentTenant())
                                .occurredAt(java.time.Instant.now())
                                .summary("Actualización de supply order "
                                        + (updated.getCode() == null ? updated.getId() : updated.getCode()))
                                .metadata(metadata)
                                .build());
            }
        } catch (Exception e) {
            log.warn("error al registrar auditoría de actualización de orden", e);
        }

        // 9. Enviar correo solo a aprobadores nuevos
        sendMessageToNewApprovers(updated, existingOrder);
        log.info("Email enviado a nuevos aprobadores");
    }

    /*
     * Actualiza la lista de planItems asignando el allocatedAmount (Monto asignado)
     * basado en el porcentaje y el total de la orden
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

    private void validateOrder(SupplyOrder order) {
        List<SupplyOrderPlanItem> planItems = order.getPlanItems();
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        Calendar deliveryDate = order.getShippingAddress().getDeliveryDate();
        validateBudgetUseCase.validate(orderTotal, planItems, deliveryDate);
        // updatePlanItemBudgets(order);
        log.info("Orden validada correctamente!.");
    }

    /**
     * Valida una orden sin actualizar los presupuestos (para actualizaciones)
     */
    /*
     * private void validateOrderWithoutBudgetUpdate(SupplyOrder order) {
     * List<SupplyOrderPlanItem> planItems = order.getPlanItems();
     * BigDecimal orderTotal =
     * SupplyOrderOperation.calculateOrderTotal().apply(order);
     * if (!isPlanItemsPercentValid(planItems)) {
     * log.
     * info("La suma de los porcentajes de los items del plan debe ser exactamente 100%. Orden: {}"
     * ,
     * order.getId());
     * throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
     * }
     * boolean isPlanItemValid = planItems.stream().anyMatch(planItem -> {
     * try {
     * return isValidPlanItem(planItem, orderTotal,
     * order.getShippingAddress().getDeliveryDate());
     * } catch (ParseException e) {
     * e.printStackTrace();
     * return false;
     * }
     * });
     * if (!isPlanItemValid) {
     * throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
     * }
     * // NO actualizar presupuestos aquí - ya fueron manejados en
     * // processPlanItemChanges
     * log.info("Orden validada correctamente (sin actualización de presupuestos)!."
     * );
     * }
     */
    private void updatePlanItemBudgets(SupplyOrder order) {
        List<SupplyOrderPlanItem> planItems = order.getPlanItems();
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);

        for (SupplyOrderPlanItem planItem : planItems) {
            BigDecimal amount = orderTotal.multiply(BigDecimal.valueOf(planItem.getPercentage()))
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            supplyPlanRepository.updateItemUsedBudget(planItem.getPlanItemId(), amount);
        }
    }

    private void sendMessageToAllApprovers(SupplyOrder supplyOrder) {
        List<String> emailApprovals = new ArrayList<>();
        supplyOrder.getApprovers().forEach(approver -> {
            emailApprovals.add(approver.getEmail());
        });
        String link = buildApprovalLink(supplyOrder.getId());
        String base = "el usuario: " + supplyOrder.getOwnerUserId()
                + " te ha agregado como aprobador en la Solicitud de Abastecimiento: "
                + supplyOrder.getDescription();
        String message = link.isBlank()
                ? base + ", ingresa al sistema para aprobarla o para solicitar más información."
                : base + ".<br/>Ingresa al sistema para aprobarla o solicitar más información: "
                        + "<a href=\"" + link + "\">Abrir solicitud</a>.";
        emailGateway.sendEmail(emailApprovals, "Solicitud de Abastecimiento No. " + supplyOrder.getId(), message);
    }

    // ==================== MÉTODOS AUXILIARES PARA ACTUALIZACIÓN
    // ====================

    /**
     * Calcula las diferencias entre los planItems antiguos y nuevos
     */
    private PlanItemDifferences calculatePlanItemDifferences(
            List<SupplyOrderPlanItem> oldItems,
            List<SupplyOrderPlanItem> newItems) {

        List<SupplyOrderPlanItem> removedItems = new ArrayList<>();
        List<SupplyOrderPlanItem> addedItems = new ArrayList<>();
        List<PlanItemChange> modifiedItems = new ArrayList<>();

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
                    modifiedItems.add(new PlanItemChange(oldItem, newItem, amountDifference));
                }
            }
        }
        return new PlanItemDifferences(removedItems, addedItems, modifiedItems);
    }

    /**
     * Procesa todos los cambios de planItems de manera unificada
     */
    private void processPlanItemChanges(PlanItemDifferences differences) {
        // 2. Aplicar diferencias de items modificados
        applyModifiedItemsChanges(differences.getModifiedItems());

        // 3. Descontar presupuesto de items nuevos
        allocateBudgetForNewItems(differences.getAddedItems());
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
     * Aplica las diferencias de presupuesto para items modificados
     */
    private void applyModifiedItemsChanges(List<PlanItemChange> modifiedItems) {
        for (PlanItemChange change : modifiedItems) {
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

    // ==================== CLASES DE APOYO ====================

    /**
     * Clase para encapsular las diferencias entre planItems
     */
    public static class PlanItemDifferences {
        private final List<SupplyOrderPlanItem> removedItems;
        private final List<SupplyOrderPlanItem> addedItems;
        private final List<PlanItemChange> modifiedItems;

        public PlanItemDifferences(List<SupplyOrderPlanItem> removedItems,
                List<SupplyOrderPlanItem> addedItems,
                List<PlanItemChange> modifiedItems) {
            this.removedItems = removedItems;
            this.addedItems = addedItems;
            this.modifiedItems = modifiedItems;
        }

        public List<SupplyOrderPlanItem> getRemovedItems() {
            return removedItems;
        }

        public List<SupplyOrderPlanItem> getAddedItems() {
            return addedItems;
        }

        public List<PlanItemChange> getModifiedItems() {
            return modifiedItems;
        }
    }

    /**
     * Clase para representar un cambio en un planItem
     */
    public static class PlanItemChange {
        private final SupplyOrderPlanItem oldItem;
        private final SupplyOrderPlanItem newItem;
        private final BigDecimal amountDifference;

        public PlanItemChange(SupplyOrderPlanItem oldItem, SupplyOrderPlanItem newItem, BigDecimal amountDifference) {
            this.oldItem = oldItem;
            this.newItem = newItem;
            this.amountDifference = amountDifference;
        }

        public SupplyOrderPlanItem getOldItem() {
            return oldItem;
        }

        public SupplyOrderPlanItem getNewItem() {
            return newItem;
        }

        public BigDecimal getAmountDifference() {
            return amountDifference;
        }
    }
}