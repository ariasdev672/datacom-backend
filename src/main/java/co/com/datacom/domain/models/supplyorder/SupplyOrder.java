package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;

@Data
@Builder(toBuilder = true)
public class SupplyOrder {
    private final String id;
    private final String subdireccion;
    private final String code;
    private final String description;
    private final ApprovalLevel approvalLevel; // ⭐ CAMBIO PRINCIPAL
    private final BigDecimal availableBudget;
    private final String warranty;
    private final String ownerUserId;
    private final String notes;
    private final SupplyOrderState state;
    private final String stateReason;
    private final Date stateDate;
    private final Boolean requiereFlete;
    private final ShippingAddress shippingAddress;
    private final List<SupplyOrderDetail> details;
    private final List<SupplyOrderApprover> approvers;
    private final List<SupplyOrderPlanItem> planItems;
    // Campos del flujo de abastecimiento (no afectan la aprobación)
    private final AssignmentInfo assignment;

    /**
     * Verifica si el usuario puede cancelar la orden
     */

    public boolean canBeCancelledByUser(String userId) {
        return ownerUserId.equals(userId);
    }

    /**
     * Verifica si la orden puede ser cancelada según su estado
     */

    public boolean canBeCancelledByState(SupplyOrderState state) {
        return (state == SupplyOrderState.PENDING_AUTHORIZATION ||
                state == SupplyOrderState.REJECTED || state == SupplyOrderState.PENDING_SUPPLY);
    }

    /**
     * Obtiene la descripción del nivel de aprobación
     */
    public String getApprovalLevelDescription() {
        return approvalLevel != null ? approvalLevel.getDescription() : null;
    }

    /**
     * Verifica si los aprobadores asignados son correctos según el nivel de
     * aprobación
     */
    public boolean hasCorrectApprovers() {
        if (approvalLevel == null || approvers == null) {
            return false;
        }

        // Verificar que existe el aprobador para VoBo
        boolean hasVoBoApprover = approvers.stream()
                .anyMatch(approver -> approver.getUserPosition().equals(approvalLevel.getVoBoRole()));

        // Verificar que existe el aprobador para decisión
        boolean hasDecisionApprover = approvers.stream()
                .anyMatch(approver -> approver.getUserPosition().equals(approvalLevel.getDecisionRole()));

        // Verificar que todos los aprobadores tienen roles válidos para este nivel
        boolean allApproversHaveValidRoles = approvers.stream()
                .allMatch(approver -> approver.getUserPosition().equals(approvalLevel.getVoBoRole()) ||
                        approver.getUserPosition().equals(approvalLevel.getDecisionRole()));

        return hasVoBoApprover && hasDecisionApprover && allApproversHaveValidRoles;
    }

    /**
     * Calcula el total de la orden
     */
    public BigDecimal calculateTotal() {
        if (details == null || details.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return details.stream()
                .map(detail -> detail.total() != null ? detail.total() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Valida si el monto total está dentro del rango del nivel de aprobación
     */
    public boolean isAmountValidForLevel() {
        if (approvalLevel == null) {
            return false;
        }
        BigDecimal total = calculateTotal();
        return approvalLevel.isAmountInRange(total);
    }

    /**
     * Verifica si la orden está vinculada a un plan
     */
    public boolean isLinkedToPlan() {
        return planItems != null && !planItems.isEmpty();
    }

    /**
     * Obtiene el total de monto asignado a planes
     */
    public BigDecimal getTotalPlanAllocatedAmount() {
        if (planItems == null || planItems.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return planItems.stream()
                .map(item -> item.getAllocatedAmount() != null ? item.getAllocatedAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public enum SupplyOrderState {
        ACTIVE,
        INACTIVE,
        REJECTED,
        PENDING_AUTHORIZATION,
        PENDING_SUPPLY,
        CANCELED,
        STOCKED;

        public String getSupplyOrderStatus() {
            return switch (this) {
                case ACTIVE -> "Activo";
                case INACTIVE -> "Inactivo";
                case REJECTED -> "Rechazado";
                case PENDING_AUTHORIZATION -> "Pendiente de autorización";
                case PENDING_SUPPLY -> "Pendiente de abastecimiento";
                case CANCELED -> "Cancelada";
                case STOCKED -> "Abastecida";
            };
        }
    }

}
