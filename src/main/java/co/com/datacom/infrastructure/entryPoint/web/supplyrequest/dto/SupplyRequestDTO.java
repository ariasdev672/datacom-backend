package co.com.datacom.infrastructure.entryPoint.web.supplyrequest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestDTO {
    private String id;
    private String nombreOrden;
    private String subdireccion;
    private String descripcionNecesidad;
    private BigDecimal presupuestoDisponible;
    private String nivelAprobacion;
    private String observacionesProductos;
    private String estado;
    private List<String> encargados;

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

    private List<ProjectDTO> proyectos;
    private List<HistoryDTO> historial;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HistoryDTO {
        private String id;
        private String estado;
        private String nota;
        private String fecha;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectDTO {
        private String id;
        private String planAbastecimientoId;
        private String planAbastecimiento;
        private String itemId;
        private String item;
        private Double porcentaje;
        private Double presupuestoDisponibleRubro;
        private Double presupuestoAsignado;
        private List<ProductDTO> productosServicios;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProductDTO {
        private String id;
        private String descripcion;
        private Double cantidad;
        private String unidadMedida;
        private BigDecimal valorUnitario;
        private String fechaInicio;
        private String fechaFin;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApproverDTO {
        private String id;
        private String usuario;
        private String rol;
        private String email;
    }
}
