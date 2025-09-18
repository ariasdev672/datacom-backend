package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.adapters;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.PurchaseOrderCodeGenerator;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.PurchaseOrderDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data.PurchaseOrderData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.mappers.PurchaseOrderDataMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
@RequiredArgsConstructor
public class PurchaseOrderDataRepositoryAdapter implements PurchaseOrderRepository {

    private final PurchaseOrderDataRepository repository;
    private final PurchaseOrderCodeGenerator codeGenerator;

    @Override
    public void createPurchaseOrder(PurchaseOrder purchaseOrder) {
        log.info("Creando PurchaseOrder en base de datos");
        PurchaseOrder toPersist = purchaseOrder;
        if (toPersist.getCode() == null || toPersist.getCode().isBlank()) {
            String code = codeGenerator.generateCode();
            toPersist = toPersist.toBuilder().code(code).build();
        }
        PurchaseOrderData data = PurchaseOrderDataMapper.toData(toPersist);
        repository.save(data);
        log.info("PurchaseOrder creada con código {}", data.getCode());
    }
}
