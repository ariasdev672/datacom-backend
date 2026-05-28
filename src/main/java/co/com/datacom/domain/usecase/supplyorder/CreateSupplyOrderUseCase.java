package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.config.multitenant.TenantContext;
import co.com.datacom.domain.models.audit.AuditEvent;
import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderFactory;
import co.com.datacom.domain.models.supplyorder.SupplyOrderOperation;
import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.entity.User;
import co.com.datacom.repository.UsuarioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

public class CreateSupplyOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateSupplyOrderUseCase.class);
    private final SupplyOrderRepository repository;
    private final EmailGateway emailGateway;
    private final String approvalUrlTemplate;
    private final RecordAuditEventUseCase recordAuditEventUseCase;
    private final ValidateBudgetUseCase validateBudgetUseCase;
    private final UsuarioRepository userRepository;

    private final ObjectMapper objectMapper;

    public CreateSupplyOrderUseCase(
            EmailGateway emailGateway,
            RecordAuditEventUseCase recordAuditEventUseCase,
            SupplyOrderRepository supplyOrderRepository,
            ValidateBudgetUseCase validateBudgetUseCase,
            UsuarioRepository userRepository, ObjectMapper objectMapper) {
        this.emailGateway = emailGateway;
        this.approvalUrlTemplate = "";
        this.recordAuditEventUseCase = recordAuditEventUseCase;
        this.repository = supplyOrderRepository;
        this.validateBudgetUseCase = validateBudgetUseCase;
        this.userRepository = userRepository;
        this.objectMapper = objectMapper;
    }

    public void execute(SupplyOrder supplyOrder) throws Exception {
        log.info("[UseCase] Validando nueva solicitud de abastecimiento");
        String json = objectMapper.writeValueAsString(supplyOrder);
        log.info("Order supply: {}", json);
        SupplyOrder order = SupplyOrderFactory.create(supplyOrder);
        // Asignar allocatedAmount (Monto asignado a cada plan dentro de la orden) a planItems basado en porcentaje y total de orden
        order = setAllocatedAmountToPlanItems(order);
        validateOrder(order);
        repository.createSupplyOrder(order);
        log.info("[UseCase] Orden de suministro creada con éxito: {}", order.getId());
        Optional<User> approverOpt = userRepository.findByUsername(order.getOwnerUserId());
        String approverName = "";
        if(approverOpt.isPresent()){
            approverName = approverOpt.map(User::getNombreTercero)
                    .filter(name -> name != null && !name.isBlank())
                    .orElse(order.getOwnerUserId());
        }
        log.info("[UseCase] Usuario propietario de la orden encontrado: {}", approverName);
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
                                .performedBy(approverName)
                                .tenantId(TenantContext.getCurrentTenant())
                                .occurredAt(java.time.Instant.now())
                                .summary("Creación de supply order "
                                        + (order.getCode() == null ? order.getId() : order.getCode()))
                                .metadata(metadata)
                                .build());
            }
        } catch (Exception e) {
            log.warn("[UseCase] error al registrar auditoría de creación de orden", e);
        }
        sendMessageToAllApprovers(order);
        log.info("[UseCase] Email enviado a los aprobadores");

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
        log.info(" [UseCase] Orden validada correctamente!.");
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

    private String buildApprovalLink(String orderId) {
        try {
            if (approvalUrlTemplate == null || approvalUrlTemplate.isBlank()) {
                return "";
            }
            // return approvalUrlTemplate.replace("{id}", orderId);
            return approvalUrlTemplate;
        } catch (Exception e) {
            log.warn(" [UseCase] No se pudo construir el link de aprobación para la orden {}: {}", orderId, e.getMessage());
            return "";
        }
    }
}
