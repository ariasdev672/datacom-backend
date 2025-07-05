package co.com.datacom.domain.models.supplyorder;

import java.util.List;

public class SupplyOrderStatusCalculator {

    private SupplyOrderStatusCalculator() {
        // Utility class - private constructor
    }

    /**
     * Calcula el estado de una solicitud de abastecimiento basado en sus aprobadores
     * @param approvers Lista de aprobadores de la solicitud
     * @return Estado de la solicitud (APPROVED, REJECTED, IN_PROGRESS)
     */
    public static SupplyOrderStatus calculateStatus(List<SupplyOrderApprover> approvers) {
        if (approvers == null || approvers.isEmpty()) {
            return SupplyOrderStatus.IN_PROGRESS;
        }

        boolean allHaveDecided = true;
        boolean allApproved = true;

        for (SupplyOrderApprover approver : approvers) {
            // Si no tiene fecha de aprobación, aún no ha decidido
            if (approver.getApprovalDate() == null) {
                allHaveDecided = false;
                allApproved = false;
            } else {
                // Ya tomó una decisión
                if (!approver.isApproved()) {
                    // Al menos uno rechazó → solicitud rechazada inmediatamente
                    return SupplyOrderStatus.REJECTED;
                }
                // Si llegó aquí, está aprobado (approved=true)
            }
        }

        // Si todos han decidido y ninguno rechazó, está aprobada
        if (allHaveDecided && allApproved) {
            return SupplyOrderStatus.APPROVED;
        }

        // En cualquier otro caso, está en progreso
        return SupplyOrderStatus.IN_PROGRESS;
    }
} 