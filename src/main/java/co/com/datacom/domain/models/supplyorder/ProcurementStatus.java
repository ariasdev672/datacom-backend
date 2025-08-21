package co.com.datacom.domain.models.supplyorder;

/**
 * Estado operativo del proceso de abastecimiento (distinto al estado de
 * aprobación).
 */
public enum ProcurementStatus {
    UNASSIGNED,
    ASSIGNED,
    IN_PURCHASE,
    RECEIVED,
    RETURNED,
    CLOSED
}
