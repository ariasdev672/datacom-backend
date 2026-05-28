package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.adapters;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderStatus;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.PurchaseOrderCodeGenerator;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.PurchaseOrderDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data.PurchaseOrderData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.mappers.PurchaseOrderDataMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @Override
    public List<PurchaseOrder> findAll() {
        return repository.findAll().stream()
                .map(po -> PurchaseOrderDataMapper.toDomain(po, po.getItems()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<PurchaseOrder> findById(String id) {
        return repository.findById(id).map(po -> PurchaseOrderDataMapper.toDomain(po, po.getItems()));
    }

    @Override
    public void updateStatus(String id, PurchaseOrderStatus newStatus) {
        var dataOpt = repository.findById(id);
        if (dataOpt.isEmpty()) {
            throw new IllegalArgumentException("PurchaseOrder no encontrada con ID: " + id);
        }
        var data = dataOpt.get();
        data.setStatus(newStatus);
        repository.save(data);
    }
}
