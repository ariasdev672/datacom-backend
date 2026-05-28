package co.com.datacom.domain.models.requisicion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Requisicion {
    private String id;
    private String proyecto;
    private String lineaAccion;
    private String mandato;
    private String municipio;
    private LocalDate fechaSolicitud;
    private String lugarEntrega;
    private LocalDate fechaEntrega;
    private String solicitante;
    private String justificacion;
    private String recomendaciones;
    private RequisicionStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Relación con ítems
    private List<RequisicionItem> items;
}
