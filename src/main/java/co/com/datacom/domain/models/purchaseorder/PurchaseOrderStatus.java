package co.com.datacom.domain.models.purchaseorder;

public enum PurchaseOrderStatus {
    QUOTING,            // EN_COTIZACION
    PENDING_ISSUE,      // PENDIENTE_GENERACION
    SENT_TO_SUPPLIER,   // ENVIADA_PROVEEDOR
    PARTIALLY_RECEIVED, // RECIBIDO_PARCIALMENTE
    CLOSED,             // CERRADA
    REJECTED            // RECHAZADA
}
