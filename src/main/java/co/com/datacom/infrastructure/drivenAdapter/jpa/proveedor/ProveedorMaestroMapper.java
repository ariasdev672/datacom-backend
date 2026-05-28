package co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor;

import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor.data.ProveedorMaestroData;

public class ProveedorMaestroMapper {

    public static ProveedorMaestro toDomain(ProveedorMaestroData data) {
        if (data == null) return null;
        return ProveedorMaestro.builder()
                .idProveedor(data.getIdProveedor())
                .nombreRazonSocial(data.getNombreRazonSocial())
                .nit(data.getNit())
                .contactoPrincipal(data.getContactoPrincipal())
                .telefono(data.getTelefono())
                .correo(data.getCorreo())
                .direccion(data.getDireccion())
                .tipoProveedor(data.getTipoProveedor())
                .estado(data.getEstado())
                .createdAt(data.getCreatedAt())
                .updatedAt(data.getUpdatedAt())
                .createdBy(data.getCreatedBy())
                .updatedBy(data.getUpdatedBy())
                .build();
    }

    public static ProveedorMaestroData toData(ProveedorMaestro domain) {
        if (domain == null) return null;
        ProveedorMaestroData data = new ProveedorMaestroData();
        data.setIdProveedor(domain.getIdProveedor() != null
                ? domain.getIdProveedor()
                : java.util.UUID.randomUUID().toString());
        data.setNombreRazonSocial(domain.getNombreRazonSocial());
        data.setNit(domain.getNit());
        data.setContactoPrincipal(domain.getContactoPrincipal());
        data.setTelefono(domain.getTelefono());
        data.setCorreo(domain.getCorreo());
        data.setDireccion(domain.getDireccion());
        data.setTipoProveedor(domain.getTipoProveedor());
        data.setEstado(domain.getEstado());
        data.setCreatedAt(domain.getCreatedAt());
        data.setUpdatedAt(domain.getUpdatedAt());
        data.setCreatedBy(domain.getCreatedBy());
        data.setUpdatedBy(domain.getUpdatedBy());
        return data;
    }
}
