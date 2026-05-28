package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra;

import co.com.datacom.domain.models.ordencompra.OrdenCompra;
import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;
import co.com.datacom.domain.models.ordencompra.gateway.OrdenCompraRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data.OrdenCompraData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor.ProveedorMaestroJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor.data.ProveedorMaestroData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class OrdenCompraRepositoryAdapter implements OrdenCompraRepository {

    private final OrdenCompraJpaRepository jpaRepository;
    private final ProveedorMaestroJpaRepository proveedorJpaRepository;

    @Override
    public OrdenCompra save(OrdenCompra ordenCompra) {
        OrdenCompraData data = OrdenCompraMapper.toData(ordenCompra);

        // Set FK proveedor if proveedorId is present
        if (ordenCompra.getProveedorId() != null) {
            Optional<ProveedorMaestroData> provOpt = proveedorJpaRepository.findById(ordenCompra.getProveedorId());
            provOpt.ifPresent(data::setProveedorMaestro);
        }

        OrdenCompraData saved = jpaRepository.save(data);
        return OrdenCompraMapper.toDomain(saved);
    }

    @Override
    public Optional<OrdenCompra> findById(String id) {
        return jpaRepository.findById(id)
                .map(OrdenCompraMapper::toDomain);
    }

    @Override
    public List<OrdenCompra> findAll() {
        return jpaRepository.findAll().stream()
                .map(OrdenCompraMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrdenCompra> findByStatus(OrdenStatus status) {
        return jpaRepository.findByStatus(status).stream()
                .map(OrdenCompraMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrdenCompra> findByProveedorId(String proveedorId) {
        return jpaRepository.findByProveedorId(proveedorId).stream()
                .map(OrdenCompraMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByNumero(String numero) {
        return jpaRepository.existsByNumero(numero);
    }

    @Override
    public boolean existsByConsecutivo(String consecutivo) {
        return jpaRepository.existsByConsecutivo(consecutivo);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public long countByConsecutivoYear(int year) {
        return jpaRepository.countByConsecutivoYear(String.valueOf(year));
    }
}
