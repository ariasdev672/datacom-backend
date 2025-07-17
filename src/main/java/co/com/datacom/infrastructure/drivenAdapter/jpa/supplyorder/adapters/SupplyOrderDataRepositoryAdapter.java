package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.adapters;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.SupplyOrderCodeGenerator;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.SupplyOrderDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderApproverData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers.SupplyOrderDataMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class SupplyOrderDataRepositoryAdapter implements SupplyOrderRepository {
    private final SupplyOrderDataRepository repository;
    private final SupplyOrderCodeGenerator codeGenerator;

    public SupplyOrderDataRepositoryAdapter(SupplyOrderDataRepository repository,
    SupplyOrderCodeGenerator codeGenerator) {
        this.repository = repository;
        this.codeGenerator = codeGenerator;
    }

    @Override
    public void createSupplyOrder(SupplyOrder supplyOrder) {
        // Generar código automáticamente si no existe
        if (supplyOrder.getCode() == null || supplyOrder.getCode().isEmpty()) {
            String generatedCode = codeGenerator.generateCode();
            supplyOrder = supplyOrder.toBuilder()
                    .code(generatedCode)
                    .build();
        }
        createSupplyOrderData(supplyOrder);
    }

    @Override
    public List<SupplyOrder> findByOwnerUserId(String ownerUserId) {
        log.info("Buscando supply orders para el owner: {}", ownerUserId);
        List<SupplyOrderData> supplyOrderDataList = repository.findAll();
        return supplyOrderDataList.stream()
                .map(SupplyOrderDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<SupplyOrder> findByApproverUserId(String approverUserId) {
        log.info("Buscando supply orders para el aprobador: {}", approverUserId);
        List<SupplyOrderData> supplyOrderDataList = repository.findByApproverUserId(approverUserId);
        return supplyOrderDataList.stream()
                .map(SupplyOrderDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void updateSupplyOrderApprover(String orderId, String approverId, boolean approved, Date approvalDate, String rejectionReason) {
        log.info("Actualizando aprobador de supply order: orderId={}, approverId={}, approved={}", orderId, approverId, approved);
        
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        
        SupplyOrderData supplyOrder = supplyOrderOpt.get();
        
        // Buscar el aprobador específico
        Optional<SupplyOrderApproverData> approverOpt = supplyOrder.getApprovers().stream()
                .filter(approver -> approver.getId().equals(approverId))
                .findFirst();
                
        if (approverOpt.isEmpty()) {
            throw new IllegalArgumentException("Aprobador no encontrado con ID: " + approverId + " para la orden: " + orderId);
        }
        
        SupplyOrderApproverData approver = approverOpt.get();
        
        // Validar que el aprobador no haya tomado una decisión previa
        if (approver.getApprovalDate() != null) {
            throw new IllegalStateException("El aprobador ya ha tomado una decisión sobre esta solicitud");
        }
        
        // Actualizar los campos del aprobador
        approver.setApproved(approved);
        approver.setApprovalDate(approvalDate);
        approver.setRejectionReason(rejectionReason);
        
        // Guardar los cambios
        repository.save(supplyOrder);
        
        log.info("Aprobador actualizado exitosamente: orderId={}, approverId={}, approved={}", orderId, approverId, approved);
    }

    private SupplyOrderData createSupplyOrderData(SupplyOrder supplyOrder){
        SupplyOrderData data = SupplyOrderDataMapper.toData(supplyOrder);
        return this.repository.save(data);
    }
}
