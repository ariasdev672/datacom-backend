package co.com.datacom.infrastructure.entryPoints.api.proveedor.dto;

import co.com.datacom.domain.models.proveedor.ProveedorMaestro;

public class ProveedorMaestroDtoMapper {

    public static ProveedorMaestro toDomain(CreateProveedorMaestroDto dto) {
        return ProveedorMaestro.builder()
                .nombreRazonSocial(dto.getNombreRazonSocial())
                .nit(dto.getNit())
                .contactoPrincipal(dto.getContactoPrincipal())
                .telefono(dto.getTelefono())
                .correo(dto.getCorreo())
                .direccion(dto.getDireccion())
                .tipoProveedor(dto.getTipoProveedor())
                .estado(dto.getEstado())
                .build();
    }

    public static ProveedorMaestroResponseDto toDto(ProveedorMaestro domain) {
        ProveedorMaestroResponseDto dto = new ProveedorMaestroResponseDto();
        dto.setIdProveedor(domain.getIdProveedor());
        dto.setNombreRazonSocial(domain.getNombreRazonSocial());
        dto.setNit(domain.getNit());
        dto.setContactoPrincipal(domain.getContactoPrincipal());
        dto.setTelefono(domain.getTelefono());
        dto.setCorreo(domain.getCorreo());
        dto.setDireccion(domain.getDireccion());
        dto.setTipoProveedor(domain.getTipoProveedor());
        dto.setEstado(domain.getEstado());
        dto.setCreatedAt(domain.getCreatedAt());
        dto.setUpdatedAt(domain.getUpdatedAt());
        dto.setCreatedBy(domain.getCreatedBy());
        dto.setUpdatedBy(domain.getUpdatedBy());
        return dto;
    }
}
