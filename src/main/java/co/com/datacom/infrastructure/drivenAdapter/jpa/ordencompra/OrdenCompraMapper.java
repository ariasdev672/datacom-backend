package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra;

import co.com.datacom.domain.models.ordencompra.*;
import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data.*;
import co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor.ProveedorMaestroMapper;

import java.util.stream.Collectors;

public class OrdenCompraMapper {

    public static OrdenCompra toDomain(OrdenCompraData data) {
        if (data == null) return null;

        OrdenCompra.OrdenCompraBuilder builder = OrdenCompra.builder()
                .idOrden(data.getIdOrden())
                .numero(data.getNumero())
                .consecutivo(data.getConsecutivo())
                .descripcionCompra(data.getDescripcionCompra())
                .areaSolicitante(data.getAreaSolicitante())
                .comprador(data.getComprador())
                .fecha(data.getFecha())
                .fechaEmision(data.getFechaEmision())
                .empresa(data.getEmpresa())
                .proyecto(data.getProyecto())
                .status(data.getStatus())
                .porcentajeIva(data.getPorcentajeIva())
                .observaciones(data.getObservaciones())
                .recomendaciones(data.getRecomendaciones())
                .subtotal(data.getSubtotal())
                .iva(data.getIva())
                .totalPagar(data.getTotalPagar())
                .totalOrden(data.getTotalOrden())
                .createdAt(data.getCreatedAt())
                .updatedAt(data.getUpdatedAt())
                .createdBy(data.getCreatedBy())
                .updatedBy(data.getUpdatedBy());

        // Map FK proveedor maestro
        if (data.getProveedorMaestro() != null) {
            builder.proveedorId(data.getProveedorMaestro().getIdProveedor());
            builder.proveedor(ProveedorMaestroMapper.toDomain(data.getProveedorMaestro()));
        }

        // Map embedded proveedor (legacy fallback)
        if (data.getProveedor() != null && data.getProveedorMaestro() == null) {
            builder.proveedor(ProveedorMaestro.builder()
                    .nombreRazonSocial(data.getProveedor().getProveedorNombre())
                    .nit(data.getProveedor().getProveedorNit())
                    .direccion(data.getProveedor().getProveedorDireccion())
                    .telefono(data.getProveedor().getProveedorTelefono())
                    .correo(data.getProveedor().getProveedorEmail())
                    .build());
        }

        if (data.getCondiciones() != null) {
            builder.condiciones(Condiciones.builder()
                    .lugarEntrega(data.getCondiciones().getLugarEntrega())
                    .fechaEntrega(data.getCondiciones().getFechaEntrega())
                    .responsableRecepcion(data.getCondiciones().getResponsableRecepcion())
                    .formaPago(data.getCondiciones().getFormaPago())
                    .plazoPago(data.getCondiciones().getPlazoPago())
                    .garantias(data.getCondiciones().getGarantias())
                    .observaciones(data.getCondiciones().getObservaciones())
                    .contacto(data.getCondiciones().getContacto())
                    .celular(data.getCondiciones().getCelular())
                    .build());
        }

        if (data.getAprobaciones() != null) {
            builder.aprobaciones(Aprobaciones.builder()
                    .elaboradoPor(data.getAprobaciones().getElaboradoPor())
                    .revisadoPor(data.getAprobaciones().getRevisadoPor())
                    .aprobadoPor(data.getAprobaciones().getAprobadoPor())
                    .build());
        }

        if (data.getItems() != null) {
            builder.items(data.getItems().stream().map(itemData ->
                OrdenItem.builder()
                        .idItem(itemData.getIdItem())
                        .numeroItem(itemData.getNumeroItem())
                        .descripcion(itemData.getDescripcion())
                        .unidad(itemData.getUnidad())
                        .cantidad(itemData.getCantidad())
                        .valorUnitario(itemData.getValorUnitario())
                        .valorTotal(itemData.getValorTotal())
                        .build()
            ).collect(Collectors.toList()));
        }

        return builder.build();
    }

    public static OrdenCompraData toData(OrdenCompra domain) {
        if (domain == null) return null;

        OrdenCompraData data = new OrdenCompraData();
        data.setIdOrden(domain.getIdOrden() != null ? domain.getIdOrden() : java.util.UUID.randomUUID().toString());
        data.setNumero(domain.getNumero());
        data.setConsecutivo(domain.getConsecutivo());
        data.setDescripcionCompra(domain.getDescripcionCompra());
        data.setAreaSolicitante(domain.getAreaSolicitante());
        data.setComprador(domain.getComprador());
        data.setFecha(domain.getFecha());
        data.setFechaEmision(domain.getFechaEmision());
        data.setEmpresa(domain.getEmpresa());
        data.setProyecto(domain.getProyecto());
        data.setStatus(domain.getStatus());
        data.setPorcentajeIva(domain.getPorcentajeIva());
        data.setObservaciones(domain.getObservaciones());
        data.setRecomendaciones(domain.getRecomendaciones());
        data.setSubtotal(domain.getSubtotal());
        data.setIva(domain.getIva());
        data.setTotalPagar(domain.getTotalPagar());
        data.setTotalOrden(domain.getTotalOrden());
        data.setCreatedAt(domain.getCreatedAt());
        data.setUpdatedAt(domain.getUpdatedAt());
        data.setCreatedBy(domain.getCreatedBy());
        data.setUpdatedBy(domain.getUpdatedBy());

        // FK proveedor - will be set by the adapter
        // Embedded proveedor (legacy)
        if (domain.getProveedor() != null && domain.getProveedorId() == null) {
            ProveedorData pv = new ProveedorData();
            pv.setProveedorNombre(domain.getProveedor().getNombreRazonSocial());
            pv.setProveedorNit(domain.getProveedor().getNit());
            pv.setProveedorDireccion(domain.getProveedor().getDireccion());
            pv.setProveedorTelefono(domain.getProveedor().getTelefono());
            pv.setProveedorEmail(domain.getProveedor().getCorreo());
            data.setProveedor(pv);
        }

        if (domain.getCondiciones() != null) {
            CondicionesData cd = new CondicionesData();
            cd.setLugarEntrega(domain.getCondiciones().getLugarEntrega());
            cd.setFechaEntrega(domain.getCondiciones().getFechaEntrega());
            cd.setResponsableRecepcion(domain.getCondiciones().getResponsableRecepcion());
            cd.setFormaPago(domain.getCondiciones().getFormaPago());
            cd.setPlazoPago(domain.getCondiciones().getPlazoPago());
            cd.setGarantias(domain.getCondiciones().getGarantias());
            cd.setObservaciones(domain.getCondiciones().getObservaciones());
            cd.setContacto(domain.getCondiciones().getContacto());
            cd.setCelular(domain.getCondiciones().getCelular());
            data.setCondiciones(cd);
        }

        if (domain.getAprobaciones() != null) {
            AprobacionesData ad = new AprobacionesData();
            ad.setElaboradoPor(domain.getAprobaciones().getElaboradoPor());
            ad.setRevisadoPor(domain.getAprobaciones().getRevisadoPor());
            ad.setAprobadoPor(domain.getAprobaciones().getAprobadoPor());
            data.setAprobaciones(ad);
        }

        if (domain.getItems() != null) {
            data.addItems(domain.getItems().stream().map(item -> {
                OrdenItemData idata = new OrdenItemData();
                idata.setIdItem(item.getIdItem() != null ? item.getIdItem() : java.util.UUID.randomUUID().toString());
                idata.setNumeroItem(item.getNumeroItem());
                idata.setDescripcion(item.getDescripcion());
                idata.setUnidad(item.getUnidad());
                idata.setCantidad(item.getCantidad());
                idata.setValorUnitario(item.getValorUnitario());
                idata.setValorTotal(item.getValorTotal());
                return idata;
            }).collect(Collectors.toList()));
        }

        return data;
    }
}
