package co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.mappers;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionItem;
import co.com.datacom.domain.models.requisicion.RequisicionStatus;
import co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.data.RequisicionData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.data.RequisicionItemData;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class RequisicionMapper {

    public static Requisicion toDomain(RequisicionData data) {
        if (data == null) return null;

        return Requisicion.builder()
                .id(data.getId())
                .proyecto(data.getProyecto())
                .lineaAccion(data.getLineaAccion())
                .mandato(data.getMandato())
                .municipio(data.getMunicipio())
                .fechaSolicitud(data.getFechaSolicitud())
                .lugarEntrega(data.getLugarEntrega())
                .fechaEntrega(data.getFechaEntrega())
                .solicitante(data.getSolicitante())
                .justificacion(data.getJustificacion())
                .recomendaciones(data.getRecomendaciones())
                .status(data.getStatus() != null ? RequisicionStatus.valueOf(data.getStatus()) : null)
                .createdAt(parseCreatedAt(data.getCreatedAt()))
                .items(data.getItems() != null ? data.getItems().stream().map(RequisicionMapper::toDomain).collect(Collectors.toList()) : new ArrayList<>())
                .build();
    }

    private static LocalDateTime parseCreatedAt(String createdAtStr) {
        if (createdAtStr == null || createdAtStr.isEmpty()) return null;
        try {
            // AuditField stores this as LocalDate.now().toString()
            return LocalDate.parse(createdAtStr).atStartOfDay();
        } catch (Exception e) {
            return null;
        }
    }

    public static RequisicionData toData(Requisicion domain) {
        if (domain == null) return null;

        RequisicionData data = RequisicionData.builder()
                .id(domain.getId())
                .proyecto(domain.getProyecto())
                .lineaAccion(domain.getLineaAccion())
                .mandato(domain.getMandato())
                .municipio(domain.getMunicipio())
                .fechaSolicitud(domain.getFechaSolicitud())
                .lugarEntrega(domain.getLugarEntrega())
                .fechaEntrega(domain.getFechaEntrega())
                .solicitante(domain.getSolicitante())
                .justificacion(domain.getJustificacion())
                .recomendaciones(domain.getRecomendaciones())
                .status(domain.getStatus() != null ? domain.getStatus().name() : null)
                .build();

        if (domain.getItems() != null) {
            data.setItems(domain.getItems().stream().map(RequisicionMapper::toData).collect(Collectors.toList()));
        }

        return data;
    }

    public static RequisicionItem toDomain(RequisicionItemData data) {
        if (data == null) return null;

        return RequisicionItem.builder()
                .id(data.getId())
                .numeroItem(data.getNumeroItem())
                .detalle(data.getDetalle())
                .unidad(data.getUnidad())
                .cantidad(data.getCantidad())
                .precioUnitario(data.getPrecioUnitario())
                .totalItem(data.getTotalItem())
                .build();
    }

    public static RequisicionItemData toData(RequisicionItem domain) {
        if (domain == null) return null;

        return RequisicionItemData.builder()
                .id(domain.getId())
                .numeroItem(domain.getNumeroItem())
                .detalle(domain.getDetalle())
                .unidad(domain.getUnidad())
                .cantidad(domain.getCantidad())
                .precioUnitario(domain.getPrecioUnitario())
                .totalItem(domain.getTotalItem())
                .build();
    }
}
