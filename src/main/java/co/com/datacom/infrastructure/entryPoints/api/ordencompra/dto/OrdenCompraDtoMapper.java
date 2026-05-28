package co.com.datacom.infrastructure.entryPoints.api.ordencompra.dto;

import co.com.datacom.domain.models.ordencompra.*;
import co.com.datacom.domain.models.proveedor.ProveedorMaestro;

import java.util.stream.Collectors;

public class OrdenCompraDtoMapper {

    public static OrdenCompra toDomain(CreateOrdenCompraDto dto) {
        OrdenCompra.OrdenCompraBuilder builder = OrdenCompra.builder()
                .numero(dto.getNumero())
                .descripcionCompra(dto.getDescripcionCompra())
                .areaSolicitante(dto.getAreaSolicitante())
                .comprador(dto.getComprador())
                .fecha(dto.getFecha())
                .fechaEmision(dto.getFechaEmision())
                .empresa(dto.getEmpresa())
                .proyecto(dto.getProyecto())
                .porcentajeIva(dto.getPorcentajeIva())
                .observaciones(dto.getObservaciones())
                .recomendaciones(dto.getRecomendaciones())
                .proveedorId(dto.getProveedorId());

        // Map items
        if (dto.getItems() != null) {
            builder.items(dto.getItems().stream().map(itemDto ->
                OrdenItem.builder()
                        .descripcion(itemDto.getDescripcion())
                        .unidad(itemDto.getUnidad())
                        .cantidad(itemDto.getCantidad())
                        .valorUnitario(itemDto.getValorUnitario())
                        .build()
            ).collect(Collectors.toList()));
        }

        // Map condiciones
        if (dto.getCondiciones() != null) {
            builder.condiciones(Condiciones.builder()
                    .formaPago(dto.getCondiciones().getFormaPago())
                    .plazoPago(dto.getCondiciones().getPlazoPago())
                    .garantias(dto.getCondiciones().getGarantias())
                    .lugarEntrega(dto.getCondiciones().getLugarEntrega())
                    .fechaEntrega(dto.getCondiciones().getFechaEntrega())
                    .observaciones(dto.getCondiciones().getObservaciones())
                    .responsableRecepcion(dto.getCondiciones().getResponsableRecepcion())
                    .contacto(dto.getCondiciones().getContacto())
                    .celular(dto.getCondiciones().getCelular())
                    .build());
        }

        // Map aprobaciones
        if (dto.getAprobaciones() != null) {
            builder.aprobaciones(Aprobaciones.builder()
                    .elaboradoPor(dto.getAprobaciones().getElaboradoPor())
                    .revisadoPor(dto.getAprobaciones().getRevisadoPor())
                    .aprobadoPor(dto.getAprobaciones().getAprobadoPor())
                    .build());
        }

        // Map legacy proveedor embebido
        if (dto.getProveedor() != null && dto.getProveedorId() == null) {
            builder.proveedor(ProveedorMaestro.builder()
                    .nombreRazonSocial(dto.getProveedor().getNombre())
                    .nit(dto.getProveedor().getNit())
                    .direccion(dto.getProveedor().getDireccion())
                    .telefono(dto.getProveedor().getTelefono())
                    .correo(dto.getProveedor().getEmail())
                    .build());
        }

        return builder.build();
    }

    public static OrdenCompraResponseDto toDto(OrdenCompra domain) {
        OrdenCompraResponseDto dto = new OrdenCompraResponseDto();
        dto.setIdOrden(domain.getIdOrden());
        dto.setNumero(domain.getNumero());
        dto.setConsecutivo(domain.getConsecutivo());
        dto.setDescripcionCompra(domain.getDescripcionCompra());
        dto.setAreaSolicitante(domain.getAreaSolicitante());
        dto.setComprador(domain.getComprador());
        dto.setFecha(domain.getFecha());
        dto.setFechaEmision(domain.getFechaEmision());
        dto.setEmpresa(domain.getEmpresa());
        dto.setProyecto(domain.getProyecto());
        dto.setStatus(domain.getStatus());
        dto.setPorcentajeIva(domain.getPorcentajeIva());
        dto.setProveedorId(domain.getProveedorId());
        dto.setObservaciones(domain.getObservaciones());
        dto.setRecomendaciones(domain.getRecomendaciones());
        dto.setSubtotal(domain.getSubtotal());
        dto.setIva(domain.getIva());
        dto.setTotalOrden(domain.getTotalOrden());
        dto.setTotalPagar(domain.getTotalPagar());
        dto.setCreatedAt(domain.getCreatedAt());
        dto.setUpdatedAt(domain.getUpdatedAt());

        // Map proveedor
        if (domain.getProveedor() != null) {
            OrdenCompraResponseDto.ProveedorResponseDto pDto = new OrdenCompraResponseDto.ProveedorResponseDto();
            pDto.setIdProveedor(domain.getProveedor().getIdProveedor());
            pDto.setNombreRazonSocial(domain.getProveedor().getNombreRazonSocial());
            pDto.setNit(domain.getProveedor().getNit());
            pDto.setContactoPrincipal(domain.getProveedor().getContactoPrincipal());
            pDto.setTelefono(domain.getProveedor().getTelefono());
            pDto.setCorreo(domain.getProveedor().getCorreo());
            pDto.setDireccion(domain.getProveedor().getDireccion());
            pDto.setTipoProveedor(domain.getProveedor().getTipoProveedor());
            pDto.setEstado(domain.getProveedor().getEstado());
            // Legacy compatibility
            pDto.setNombre(domain.getProveedor().getNombreRazonSocial());
            pDto.setEmail(domain.getProveedor().getCorreo());
            dto.setProveedor(pDto);
        }

        // Map items
        if (domain.getItems() != null) {
            dto.setItems(domain.getItems().stream().map(item -> {
                OrdenCompraResponseDto.OrdenItemResponseDto iDto = new OrdenCompraResponseDto.OrdenItemResponseDto();
                iDto.setIdItem(item.getIdItem());
                iDto.setNumeroItem(item.getNumeroItem());
                iDto.setDescripcion(item.getDescripcion());
                iDto.setUnidad(item.getUnidad());
                iDto.setCantidad(item.getCantidad());
                iDto.setValorUnitario(item.getValorUnitario());
                iDto.setValorTotal(item.getValorTotal());
                return iDto;
            }).collect(Collectors.toList()));
        }

        // Map condiciones
        if (domain.getCondiciones() != null) {
            OrdenCompraResponseDto.CondicionesResponseDto cDto = new OrdenCompraResponseDto.CondicionesResponseDto();
            cDto.setFormaPago(domain.getCondiciones().getFormaPago());
            cDto.setPlazoPago(domain.getCondiciones().getPlazoPago());
            cDto.setGarantias(domain.getCondiciones().getGarantias());
            cDto.setLugarEntrega(domain.getCondiciones().getLugarEntrega());
            cDto.setFechaEntrega(domain.getCondiciones().getFechaEntrega());
            cDto.setObservaciones(domain.getCondiciones().getObservaciones());
            cDto.setResponsableRecepcion(domain.getCondiciones().getResponsableRecepcion());
            cDto.setContacto(domain.getCondiciones().getContacto());
            cDto.setCelular(domain.getCondiciones().getCelular());
            dto.setCondiciones(cDto);
        }

        // Map aprobaciones
        if (domain.getAprobaciones() != null) {
            OrdenCompraResponseDto.AprobacionesResponseDto aDto = new OrdenCompraResponseDto.AprobacionesResponseDto();
            aDto.setElaboradoPor(domain.getAprobaciones().getElaboradoPor());
            aDto.setRevisadoPor(domain.getAprobaciones().getRevisadoPor());
            aDto.setAprobadoPor(domain.getAprobaciones().getAprobadoPor());
            dto.setAprobaciones(aDto);
        }

        return dto;
    }
}
