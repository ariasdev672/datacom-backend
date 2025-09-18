package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class UpdateSupplierForSupplyOrderUseCase {
    private final SupplyOrderRepository repository;

    public void execute(String orderId, SupplierInfo supplierInfo, String requesterUserId) {
        if (orderId == null || orderId.isBlank())
            throw new IllegalArgumentException("orderId requerido");
        if (requesterUserId == null || requesterUserId.isBlank())
            throw new IllegalArgumentException("requesterUserId requerido");

        SupplyOrder order = repository.findById(orderId);
        boolean isLeader = true; // TODO: integrar con seguridad; por ahora permitimos
        boolean isAssignee = order.getAssignment() != null && requesterUserId.equals(order.getAssignment().getUserId());
        if (!isLeader && !isAssignee) {
            throw new IllegalStateException("No autorizado para actualizar proveedor");
        }
        repository.updateSupplier(orderId, supplierInfo);
        log.info("Proveedor actualizado para orden {}", orderId);
    }
}
