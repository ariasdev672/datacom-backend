package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.adapters;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.SupplyOrderDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers.SupplyOrderDataMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class SupplyOrderDataRepositoryAdapter implements SupplyOrderRepository {
    private final SupplyOrderDataRepository repository;

    public SupplyOrderDataRepositoryAdapter(SupplyOrderDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public void createSupplyOrder(SupplyOrder supplyOrder) {
        createSupplyOrderData(supplyOrder);
    }

    @Override
    public List<SupplyOrder> findByOwnerUserId(String ownerUserId) {
        log.info("Buscando supply orders para el owner: {}", ownerUserId);
        List<SupplyOrderData> supplyOrderDataList = repository.findByOwnerUserId(ownerUserId);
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

    private SupplyOrderData createSupplyOrderData(SupplyOrder supplyOrder){
        SupplyOrderData data = SupplyOrderDataMapper.toData(supplyOrder);
        return this.repository.save(data);
    }
}
