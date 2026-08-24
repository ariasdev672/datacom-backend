package co.com.datacom.domain.models.supplyrequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequest {
    private String id;
    private String nombreOrden;
    private String subdireccion;
    private String descripcionNecesidad;
    private BigDecimal presupuestoDisponible;
    private String nivelAprobacion;
    private String observacionesProductos;
    private String estado;
    private List<String> encargados;
    private String notaDevolucion;

    // Datos de entrega
    private String departamento;
    private String municipio;
    private String direccion;
    private String contacto;
    private String telefono;
    private String fechaEntrega;
    private Boolean requiereFlete;
    private String garantias;
    private String departamentoId;
    private String departamentoNombre;
    private String areaNombre;

    // Relaciones
    private List<SupplyRequestProject> proyectos;
    private List<SupplyRequestHistory> historial;

    // Trazabilidad
    private Calendar createdAt;
    private Calendar updatedAt;

    /**
     * Cambia el estado de la solicitud a 'DEVUELTO' sitemáticamente.
     * Solo se permite devolver si no ha sido rechazada previamente.
     */
    public void devolver(String nota) {
        if ("RECHAZADO".equals(this.estado)) {
            throw co.com.datacom.domain.models.shared.exceptions.BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        this.estado = "DEVUELTO";
        this.notaDevolucion = nota;
        this.addHistory("DEVUELTO", nota);
    }

    public void addHistory(String nuevoEstado, String nota) {
        if (this.historial == null) {
            this.historial = new ArrayList<>();
        }
        this.historial.add(SupplyRequestHistory.builder()
                .id(UUID.randomUUID().toString())
                .requestId(this.id)
                .estado(nuevoEstado)
                .nota(nota)
                .fecha(LocalDateTime.now())
                .build());
    }
}
