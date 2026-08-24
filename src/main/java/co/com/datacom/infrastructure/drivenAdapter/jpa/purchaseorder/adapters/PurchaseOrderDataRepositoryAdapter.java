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
import org.springframework.transaction.annotation.Transactional;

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
    @Transactional(readOnly = true)
    public List<PurchaseOrder> findAll() {
        List<PurchaseOrderData> records;
        try {
            records = repository.findAllWithItems();
        } catch (Exception ex) {
            log.warn("No fue posible cargar purchase orders con items; se usa findAll básico", ex);
            records = repository.findAll();
        }

        return records.stream()
                .map(this::safeToDomain)
                .filter(java.util.Objects::nonNull)
                .collect(Collectors.toList());
    }

    private PurchaseOrder safeToDomain(PurchaseOrderData data) {
        try {
            return PurchaseOrderDataMapper.toDomain(data, data.getItems());
        } catch (Exception ex) {
            log.warn("PurchaseOrder omitida por error de mapeo: {}", data != null ? data.getId() : "null", ex);
            return null;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseOrder> findById(String id) {
        return repository.findByIdWithItems(id)
                .map(po -> PurchaseOrderDataMapper.toDomain(po, po.getItems()));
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

    @Override
    public void update(PurchaseOrder purchaseOrder) {
        if (purchaseOrder == null || purchaseOrder.getId() == null || purchaseOrder.getId().isBlank()) {
            throw new IllegalArgumentException("PurchaseOrder e id son requeridos para actualizar");
        }

        PurchaseOrderData existing = repository.findById(purchaseOrder.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "PurchaseOrder no encontrada con ID: " + purchaseOrder.getId()));

        existing.setAssignedToUserId(purchaseOrder.getAssignedToUserId());
        existing.setSupplierId(purchaseOrder.getSupplierId());
        existing.setStatus(purchaseOrder.getStatus());
        existing.setQuotationNumber(purchaseOrder.getQuotationNumber());
        existing.setPaymentTerms(purchaseOrder.getPaymentTerms());
        existing.setAgreedDeliveryDate(PurchaseOrderDataMapper.toCalendar(purchaseOrder.getAgreedDeliveryDate()));

        if (purchaseOrder.getItems() != null) {
            PurchaseOrderData mapped = PurchaseOrderDataMapper.toData(purchaseOrder);
            existing.setItems(mapped.getItems());
        }

        repository.save(existing);
        log.info("PurchaseOrder actualizada con código {}", existing.getCode());
    }
}
