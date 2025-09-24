package co.com.datacom.domain.usecase.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderDetail;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetPurchaseOrderDetailUseCase {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final SupplyOrderRepository supplyOrderRepository;
    private final SupplierRepository supplierRepository;

    public PurchaseOrderDetail execute(String purchaseOrderId) {
        if (purchaseOrderId == null || purchaseOrderId.isBlank()) {
            throw new IllegalArgumentException("id es requerido");
        }

        PurchaseOrder po = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() -> new IllegalArgumentException("PurchaseOrder no encontrada: " + purchaseOrderId));

        SupplyOrder so = null;
        if (po.getSupplyOrderId() != null && !po.getSupplyOrderId().isBlank()) {
            so = supplyOrderRepository.findById(po.getSupplyOrderId());
        }

        SupplierInfo supplier = null;
        if (po.getSupplierId() != null && !po.getSupplierId().isBlank()) {
            var supplierOpt = supplierRepository.findByNit(po.getSupplierId());
            if (supplierOpt.isPresent()) {
                var s = supplierOpt.get();
                supplier = SupplierInfo.builder()
                        .supplierId(s.getId())
                        .name(s.getName())
                        .nit(s.getNit())
                        .contactName(s.getContactName())
                        .email(s.getEmail())
                        .phone(s.getPhone())
                        .address(s.getAddress())
                        .build();
            }
        }

        return PurchaseOrderDetail.builder()
                .purchaseOrder(po)
                .supplyOrder(so)
                .supplier(supplier)
                .build();
    }
}


