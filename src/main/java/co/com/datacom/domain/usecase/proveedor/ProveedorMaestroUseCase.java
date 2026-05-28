package co.com.datacom.domain.usecase.proveedor;

import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;
import co.com.datacom.domain.models.proveedor.gateway.ProveedorMaestroRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class ProveedorMaestroUseCase {

    private final ProveedorMaestroRepository repository;

    public ProveedorMaestro create(ProveedorMaestro proveedor) {
        if (repository.existsByNit(proveedor.getNit())) {
            throw new IllegalArgumentException("El NIT ya existe: " + proveedor.getNit());
        }
        proveedor.setIdProveedor(UUID.randomUUID().toString());
        if (proveedor.getEstado() == null) {
            proveedor.setEstado(EstadoProveedor.ACTIVO);
        }
        proveedor.setCreatedAt(LocalDateTime.now());
        proveedor.setUpdatedAt(LocalDateTime.now());
        return repository.save(proveedor);
    }

    public ProveedorMaestro getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proveedor no encontrado: " + id));
    }

    public List<ProveedorMaestro> getAll(String estado, String tipo, String query) {
        if (query != null && !query.isBlank()) {
            return repository.searchByNombreOrNit(query);
        }
        if (estado != null && tipo != null) {
            return repository.findByEstadoAndTipo(
                    EstadoProveedor.valueOf(estado),
                    TipoProveedor.valueOf(tipo));
        }
        if (estado != null) {
            return repository.findByEstado(EstadoProveedor.valueOf(estado));
        }
        if (tipo != null) {
            return repository.findByTipoProveedor(TipoProveedor.valueOf(tipo));
        }
        return repository.findAll();
    }

    public ProveedorMaestro update(String id, ProveedorMaestro input) {
        ProveedorMaestro existing = getById(id);

        // Validar NIT duplicado si cambió
        if (input.getNit() != null && !input.getNit().equals(existing.getNit())) {
            if (repository.existsByNitAndIdNot(input.getNit(), id)) {
                throw new IllegalArgumentException("El NIT ya existe: " + input.getNit());
            }
            existing.setNit(input.getNit());
        }

        if (input.getNombreRazonSocial() != null) existing.setNombreRazonSocial(input.getNombreRazonSocial());
        if (input.getContactoPrincipal() != null) existing.setContactoPrincipal(input.getContactoPrincipal());
        if (input.getTelefono() != null) existing.setTelefono(input.getTelefono());
        if (input.getCorreo() != null) existing.setCorreo(input.getCorreo());
        if (input.getDireccion() != null) existing.setDireccion(input.getDireccion());
        if (input.getTipoProveedor() != null) existing.setTipoProveedor(input.getTipoProveedor());

        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    public ProveedorMaestro toggleEstado(String id) {
        ProveedorMaestro existing = getById(id);
        EstadoProveedor nuevoEstado = existing.getEstado() == EstadoProveedor.ACTIVO
                ? EstadoProveedor.INACTIVO
                : EstadoProveedor.ACTIVO;
        existing.setEstado(nuevoEstado);
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    public ProveedorMaestro changeEstado(String id, EstadoProveedor nuevoEstado) {
        ProveedorMaestro existing = getById(id);
        existing.setEstado(nuevoEstado);
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }
}
