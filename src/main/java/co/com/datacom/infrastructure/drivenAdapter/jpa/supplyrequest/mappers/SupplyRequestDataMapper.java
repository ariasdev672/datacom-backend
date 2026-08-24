package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.mappers;

import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.SupplyRequestProduct;
import co.com.datacom.domain.models.supplyrequest.SupplyRequestProject;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestProductData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestProjectData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyRequestDataMapper {
    public static SupplyRequestData toData(SupplyRequest entity) {
        if (entity == null) return null;

        SupplyRequestData data = SupplyRequestData.builder()
                .id(entity.getId())
                .nombreOrden(entity.getNombreOrden())
                .subdireccion(entity.getSubdireccion())
                .descripcionNecesidad(entity.getDescripcionNecesidad())
                .presupuestoDisponible(entity.getPresupuestoDisponible())
                .nivelAprobacion(entity.getNivelAprobacion())
                .observacionesProductos(entity.getObservacionesProductos())
                .estado(entity.getEstado())
                .encargados(entity.getEncargados())
                .notaDevolucion(entity.getNotaDevolucion())
                .departamento(entity.getDepartamento())
                .municipio(entity.getMunicipio())
                .direccion(entity.getDireccion())
                .contacto(entity.getContacto())
                .telefono(entity.getTelefono())
                .fechaEntrega(sanitize(entity.getFechaEntrega()))
                .requiereFlete(entity.getRequiereFlete())
                .garantias(entity.getGarantias())
                .departamentoId(entity.getDepartamentoId())
                .departamentoNombre(entity.getDepartamentoNombre())
                .areaNombre(entity.getAreaNombre())
                .createdAt(parseStringSafe(entity.getCreatedAt()))
                .build();

        if (entity.getProyectos() != null) {
            data.setProyectos(entity.getProyectos().stream()
                    .map(SupplyRequestDataMapper::toProjectData)
                    .collect(Collectors.toList()));
        }

        if (entity.getHistorial() != null) {
            data.setHistorial(entity.getHistorial().stream()
                    .map(SupplyRequestDataMapper::toHistoryData)
                    .collect(Collectors.toList()));
        }

        return data;
    }


    public static void updateData(SupplyRequestData data, SupplyRequest entity) {
        if (data == null || entity == null) return;

        data.setNombreOrden(entity.getNombreOrden());
        data.setSubdireccion(entity.getSubdireccion());
        data.setDescripcionNecesidad(entity.getDescripcionNecesidad());
        data.setPresupuestoDisponible(entity.getPresupuestoDisponible());
        data.setNivelAprobacion(entity.getNivelAprobacion());
        data.setObservacionesProductos(entity.getObservacionesProductos());
        data.setEstado(entity.getEstado());
        data.setEncargados(entity.getEncargados());
        data.setNotaDevolucion(entity.getNotaDevolucion());
        data.setDepartamento(entity.getDepartamento());
        data.setMunicipio(entity.getMunicipio());
        data.setDireccion(entity.getDireccion());
        data.setContacto(entity.getContacto());
        data.setTelefono(entity.getTelefono());
        data.setFechaEntrega(sanitize(entity.getFechaEntrega()));
        data.setRequiereFlete(entity.getRequiereFlete());
        data.setGarantias(entity.getGarantias());
        data.setDepartamentoId(entity.getDepartamentoId());
        data.setDepartamentoNombre(entity.getDepartamentoNombre());
        data.setAreaNombre(entity.getAreaNombre());

        // Map child collections
        if (entity.getProyectos() != null) {
            data.setProyectos(entity.getProyectos().stream()
                    .map(SupplyRequestDataMapper::toProjectData)
                    .collect(Collectors.toList()));
        }

        if (entity.getHistorial() != null) {
            data.setHistorial(entity.getHistorial().stream()
                    .map(SupplyRequestDataMapper::toHistoryData)
                    .collect(Collectors.toList()));
        }
    }

    public static SupplyRequest toEntity(SupplyRequestData data) {
        if (data == null) return null;

        return SupplyRequest.builder()
                .id(data.getId())
                .nombreOrden(data.getNombreOrden())
                .subdireccion(data.getSubdireccion())
                .descripcionNecesidad(data.getDescripcionNecesidad())
                .presupuestoDisponible(data.getPresupuestoDisponible())
                .nivelAprobacion(data.getNivelAprobacion())
                .observacionesProductos(data.getObservacionesProductos())
                .estado(data.getEstado())
                .encargados(data.getEncargados())
                .notaDevolucion(data.getNotaDevolucion())
                .departamento(data.getDepartamento())
                .municipio(data.getMunicipio())
                .direccion(data.getDireccion())
                .contacto(data.getContacto())
                .telefono(data.getTelefono())
                .fechaEntrega(data.getFechaEntrega())
                .requiereFlete(data.getRequiereFlete())
                .garantias(data.getGarantias())
                .departamentoId(data.getDepartamentoId())
                .departamentoNombre(data.getDepartamentoNombre())
                .areaNombre(data.getAreaNombre())
                .createdAt(parseCalendarSafe(data.getCreatedAt()))
                .proyectos(data.getProyectos() != null ?
                        data.getProyectos().stream().map(SupplyRequestDataMapper::toProjectEntity).collect(Collectors.toList()) : null)
                .historial(data.getHistorial() != null ?
                        data.getHistorial().stream().map(SupplyRequestDataMapper::toHistoryEntity).collect(Collectors.toList()) : null)
                .build();
    }

    private static SupplyRequestProjectData toProjectData(SupplyRequestProject entity) {
        if (entity == null) return null;
        // Map products separately so we can set them via setter (to set projectData on each product)
        java.util.List<SupplyRequestProductData> productos = entity.getProductosServicios() != null ?
                entity.getProductosServicios().stream().map(SupplyRequestDataMapper::toProductData).collect(Collectors.toList()) : null;

        SupplyRequestProjectData projectData = SupplyRequestProjectData.builder()
                .id(entity.getId())
                .planAbastecimientoId(entity.getPlanAbastecimientoId())
                .planAbastecimiento(entity.getPlanAbastecimiento())
                .itemId(entity.getItemId())
                .item(entity.getItem())
                .porcentaje(entity.getPorcentaje())
                .presupuestoDisponibleRubro(entity.getPresupuestoDisponibleRubro())
                .presupuestoAsignado(entity.getPresupuestoAsignado())
                .build();

        projectData.setProductosServicios(productos);
        return projectData;
    }

    private static SupplyRequestProject toProjectEntity(SupplyRequestProjectData data) {
        if (data == null) return null;
        return SupplyRequestProject.builder()
                .id(data.getId())
                .requestId(data.getSupplyRequestData() != null ? data.getSupplyRequestData().getId() : null)
                .planAbastecimientoId(data.getPlanAbastecimientoId())
                .planAbastecimiento(data.getPlanAbastecimiento())
                .itemId(data.getItemId())
                .item(data.getItem())
                .porcentaje(data.getPorcentaje())
                .presupuestoDisponibleRubro(data.getPresupuestoDisponibleRubro())
                .presupuestoAsignado(data.getPresupuestoAsignado())
                .productosServicios(data.getProductosServicios() != null ?
                        data.getProductosServicios().stream().map(SupplyRequestDataMapper::toProductEntity).collect(Collectors.toList()) : null)
                .build();
    }

    private static SupplyRequestProductData toProductData(SupplyRequestProduct entity) {
        if (entity == null) return null;
        return SupplyRequestProductData.builder()
                .id(entity.getId())
                .descripcion(entity.getDescripcion())
                .cantidad(entity.getCantidad())
                .unidadMedida(entity.getUnidadMedida())
                .valorUnitario(entity.getValorUnitario())
                .fechaInicio(entity.getFechaInicio())
                .fechaFin(entity.getFechaFin())
                .build();
    }

    private static SupplyRequestProduct toProductEntity(SupplyRequestProductData data) {
        if (data == null) return null;
        return SupplyRequestProduct.builder()
                .id(data.getId())
                .projectId(data.getProjectData() != null ? data.getProjectData().getId() : null)
                .descripcion(data.getDescripcion())
                .cantidad(data.getCantidad())
                .unidadMedida(data.getUnidadMedida())
                .valorUnitario(data.getValorUnitario())
                .fechaInicio(data.getFechaInicio())
                .fechaFin(data.getFechaFin())
                .build();
    }
    
    private static co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestHistoryData toHistoryData(co.com.datacom.domain.models.supplyrequest.SupplyRequestHistory entity) {
        if (entity == null) return null;
        return co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestHistoryData.builder()
                .id(entity.getId())
                .supplyRequestId(entity.getRequestId())
                .estado(entity.getEstado())
                .nota(entity.getNota())
                .fecha(entity.getFecha())
                .build();
    }

    private static co.com.datacom.domain.models.supplyrequest.SupplyRequestHistory toHistoryEntity(co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestHistoryData data) {
        if (data == null) return null;
        return co.com.datacom.domain.models.supplyrequest.SupplyRequestHistory.builder()
                .id(data.getId())
                .requestId(data.getSupplyRequestId())
                .estado(data.getEstado())
                .nota(data.getNota())
                .fecha(data.getFecha())
                .build();
    }
    
    // Método auxiliar para parseo de Strings ISO8601 a Calendar que viene de AuditField
    private static java.util.Calendar parseCalendarSafe(String dateString) {
        if (dateString == null) return null;
        try {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.setTime(java.text.SimpleDateFormat.getDateInstance().parse(dateString));
            return cal;
        } catch (Exception e) {
            return null;
        }
    }
    
    private static String parseStringSafe(java.util.Calendar cal) {
        if(cal == null) return null;
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(cal.getTime());
        }catch(Exception e){
            return null;
        }
    }

    private static String sanitize(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        return value;
    }
}
