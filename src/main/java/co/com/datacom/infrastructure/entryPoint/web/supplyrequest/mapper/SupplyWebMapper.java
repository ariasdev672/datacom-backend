package co.com.datacom.infrastructure.entryPoint.web.supplyrequest.mapper;

import co.com.datacom.domain.models.supplyrequest.*;
import co.com.datacom.infrastructure.entryPoint.web.supplyrequest.dto.SupplyRequestDTO;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.stream.Collectors;

@Component
public class SupplyWebMapper {

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public SupplyRequest toDomain(SupplyRequestDTO dto) {
        if (dto == null) return null;

        return SupplyRequest.builder()
                .id(dto.getId())
                .nombreOrden(dto.getNombreOrden())
                .subdireccion(dto.getSubdireccion())
                .descripcionNecesidad(dto.getDescripcionNecesidad())
                .presupuestoDisponible(dto.getPresupuestoDisponible())
                .nivelAprobacion(dto.getNivelAprobacion())
                .observacionesProductos(dto.getObservacionesProductos())
                .estado(dto.getEstado())
                .encargados(dto.getEncargados())
                .departamento(dto.getDepartamento())
                .municipio(dto.getMunicipio())
                .direccion(dto.getDireccion())
                .contacto(dto.getContacto())
                .telefono(dto.getTelefono())
                .fechaEntrega(dto.getFechaEntrega())
                .requiereFlete(dto.getRequiereFlete())
                .garantias(dto.getGarantias())
                .departamentoId(dto.getDepartamentoId())
                .departamentoNombre(dto.getDepartamentoNombre())
                .areaNombre(dto.getAreaNombre())
                .proyectos(dto.getProyectos() != null ?
                        dto.getProyectos().stream().map(this::toProjectDomain).collect(Collectors.toList()) : null)
                .build();
    }

    public SupplyRequestDTO toDTO(SupplyRequest domain) {
        if (domain == null) return null;

        return SupplyRequestDTO.builder()
                .id(domain.getId())
                .nombreOrden(domain.getNombreOrden())
                .subdireccion(domain.getSubdireccion())
                .descripcionNecesidad(domain.getDescripcionNecesidad())
                .presupuestoDisponible(domain.getPresupuestoDisponible())
                .nivelAprobacion(domain.getNivelAprobacion())
                .observacionesProductos(domain.getObservacionesProductos())
                .estado(domain.getEstado())
                .encargados(domain.getEncargados())
                .departamento(domain.getDepartamento())
                .municipio(domain.getMunicipio())
                .direccion(domain.getDireccion())
                .contacto(domain.getContacto())
                .telefono(domain.getTelefono())
                .fechaEntrega(domain.getFechaEntrega())
                .requiereFlete(domain.getRequiereFlete())
                .garantias(domain.getGarantias())
                .departamentoId(domain.getDepartamentoId())
                .departamentoNombre(domain.getDepartamentoNombre())
                .areaNombre(domain.getAreaNombre())
                .proyectos(domain.getProyectos() != null ?
                        domain.getProyectos().stream().map(this::toProjectDTO).collect(Collectors.toList()) : null)
                .historial(domain.getHistorial() != null ?
                        domain.getHistorial().stream().map(this::toHistoryDTO).collect(Collectors.toList()) : null)
                .build();
    }

    private SupplyRequestProject toProjectDomain(SupplyRequestDTO.ProjectDTO dto) {
        if (dto == null) return null;
        return SupplyRequestProject.builder()
                .id(dto.getId())
                .planAbastecimientoId(dto.getPlanAbastecimientoId())
                .planAbastecimiento(dto.getPlanAbastecimiento())
                .itemId(dto.getItemId())
                .item(dto.getItem())
                .porcentaje(dto.getPorcentaje())
                .presupuestoDisponibleRubro(dto.getPresupuestoDisponibleRubro())
                .presupuestoAsignado(dto.getPresupuestoAsignado())
                .productosServicios(dto.getProductosServicios() != null ?
                        dto.getProductosServicios().stream().map(this::toProductDomain).collect(Collectors.toList()) : null)
                .build();
    }

    private SupplyRequestDTO.ProjectDTO toProjectDTO(SupplyRequestProject domain) {
        if (domain == null) return null;
        return SupplyRequestDTO.ProjectDTO.builder()
                .id(domain.getId())
                .planAbastecimientoId(domain.getPlanAbastecimientoId())
                .planAbastecimiento(domain.getPlanAbastecimiento())
                .itemId(domain.getItemId())
                .item(domain.getItem())
                .porcentaje(domain.getPorcentaje())
                .presupuestoDisponibleRubro(domain.getPresupuestoDisponibleRubro())
                .presupuestoAsignado(domain.getPresupuestoAsignado())
                .productosServicios(domain.getProductosServicios() != null ?
                        domain.getProductosServicios().stream().map(this::toProductDTO).collect(Collectors.toList()) : null)
                .build();
    }

    private SupplyRequestProduct toProductDomain(SupplyRequestDTO.ProductDTO dto) {
        if (dto == null) return null;
        return SupplyRequestProduct.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .cantidad(dto.getCantidad())
                .unidadMedida(dto.getUnidadMedida())
                .valorUnitario(dto.getValorUnitario())
                .fechaInicio(parseLocalDate(dto.getFechaInicio()))
                .fechaFin(parseLocalDate(dto.getFechaFin()))
                .build();
    }

    private SupplyRequestDTO.ProductDTO toProductDTO(SupplyRequestProduct domain) {
        if (domain == null) return null;
        return SupplyRequestDTO.ProductDTO.builder()
                .id(domain.getId())
                .descripcion(domain.getDescripcion())
                .cantidad(domain.getCantidad())
                .unidadMedida(domain.getUnidadMedida())
                .valorUnitario(domain.getValorUnitario())
                .fechaInicio(domain.getFechaInicio() != null ? domain.getFechaInicio().toString() : null)
                .fechaFin(domain.getFechaFin() != null ? domain.getFechaFin().toString() : null)
                .build();
    }

    private SupplyRequestDTO.HistoryDTO toHistoryDTO(SupplyRequestHistory domain) {
        if (domain == null) return null;
        return SupplyRequestDTO.HistoryDTO.builder()
                .id(domain.getId())
                .estado(domain.getEstado())
                .nota(domain.getNota())
                .fecha(domain.getFecha() != null ? domain.getFecha().toString() : null)
                .build();
    }

    private LocalDate parseLocalDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) return null;
        try {
            return LocalDate.parse(dateStr);
        } catch (Exception e) {
            return null;
        }
    }

    private Calendar parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) return null;
        try {
            Calendar cal = Calendar.getInstance();
            cal.setTime(dateFormat.parse(dateStr));
            return cal;
        } catch (ParseException e) {
            return null;
        }
    }

    private String formatDate(Calendar cal) {
        if (cal == null) return null;
        return dateFormat.format(cal.getTime());
    }
}
