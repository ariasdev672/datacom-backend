package co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor;

import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;
import co.com.datacom.domain.models.proveedor.gateway.ProveedorMaestroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProveedorMaestroRepositoryAdapter implements ProveedorMaestroRepository {

    private final ProveedorMaestroJpaRepository jpaRepository;

    @Override
    public ProveedorMaestro save(ProveedorMaestro proveedor) {
        var data = ProveedorMaestroMapper.toData(proveedor);
        var saved = jpaRepository.save(data);
        return ProveedorMaestroMapper.toDomain(saved);
    }

    @Override
    public Optional<ProveedorMaestro> findById(String id) {
        return jpaRepository.findById(id).map(ProveedorMaestroMapper::toDomain);
    }

    @Override
    public List<ProveedorMaestro> findAll() {
        return jpaRepository.findAll().stream()
                .map(ProveedorMaestroMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProveedorMaestro> findByEstado(EstadoProveedor estado) {
        return jpaRepository.findByEstado(estado).stream()
                .map(ProveedorMaestroMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProveedorMaestro> findByTipoProveedor(TipoProveedor tipo) {
        return jpaRepository.findByTipoProveedor(tipo).stream()
                .map(ProveedorMaestroMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProveedorMaestro> findByEstadoAndTipo(EstadoProveedor estado, TipoProveedor tipo) {
        return jpaRepository.findByEstadoAndTipoProveedor(estado, tipo).stream()
                .map(ProveedorMaestroMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProveedorMaestro> searchByNombreOrNit(String query) {
        return jpaRepository.searchByNombreOrNit(query).stream()
                .map(ProveedorMaestroMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByNit(String nit) {
        return jpaRepository.existsByNit(nit);
    }

    @Override
    public boolean existsByNitAndIdNot(String nit, String id) {
        return jpaRepository.existsByNitAndIdProveedorNot(nit, id);
    }
}
