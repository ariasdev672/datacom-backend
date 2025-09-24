package co.com.datacom.domain.usecase.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetPurchaseOrderByIdUseCase {
    private final PurchaseOrderRepository repository;
    private final SupplierRepository supplierRepository;

    public PurchaseOrder execute(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id es requerido");
        }
        PurchaseOrder order = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("PurchaseOrder no encontrada: " + id));

        if (order.getSupplierId() == null || order.getSupplierId().isBlank()) {
            return order;
        }

        var supplierOpt = supplierRepository.findById(order.getSupplierId());
        if (supplierOpt.isEmpty()) {
            return order;
        }

        var supplier = supplierOpt.get();
        SupplierInfo supplierInfo = SupplierInfo.builder()
                .supplierId(supplier.getId())
                .name(supplier.getName())
                .nit(supplier.getNit())
                .contactName(supplier.getContactName())
                .email(supplier.getEmail())
                .phone(supplier.getPhone())
                .address(supplier.getAddress())
                .build();

        return order.toBuilder().supplier(supplierInfo).build();
    }
}
