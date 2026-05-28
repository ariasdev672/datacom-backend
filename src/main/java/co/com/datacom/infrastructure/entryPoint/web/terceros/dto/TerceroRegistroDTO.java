package co.com.datacom.infrastructure.entryPoint.web.terceros.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TerceroRegistroDTO {
    private String id;
    private String tipoTercero;
    private Identificacion identificacion;
    private InformacionBasica informacionBasica;
    private Contacto contacto;
    private Tributario tributario;
    private Financiero financiero;
    private Bancario bancario;
    private RepresentanteLegal representanteLegal;
    private String estado;
    private String observaciones;

    /** Condiciones de pago acordadas con el proveedor (contado, crédito, cuotas, meses de pago). */
    private FormaPago formaPago;

    // Mantener compatibilidad con la estructura anterior
    private InformacionFinanciera informacionFinanciera;
    private InformacionTributaria informacionTributaria;
    private Auditoria auditoria;

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Identificacion {
        private String tipoDocumento;
        private String numeroDocumento;
        private String tipoPersona;
        private String nombre;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class InformacionBasica {
        private String razonSocial;
        private String nombreComercial;
        private String nombres;
        private String apellidos;
        private String representanteLegal;
        private String direccion;
        private String ciudad;
        private String departamento;
        private String telefono;
        private String email;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Contacto {
        private String telefono;
        private String email;
        private String direccion;
        private String ciudad;
        private String departamento;
        private String pais;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Tributario {
        private String rut;
        private String regimen;
        private String actividadEconomica;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Financiero {
        private Double ingresos;
        private Double activos;
        private Double pasivos;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Bancario {
        private String banco;
        private String tipoCuenta;
        private String numeroCuenta;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class RepresentanteLegal {
        private String nombre;
        private Boolean aceptacionPoliticas;
        private String firma;
    }

    // Legacy compatibility classes
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class InformacionFinanciera {
        private String banco;
        private String tipoCuenta;
        private String numeroCuenta;
        private String titularCuenta;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class InformacionTributaria {
        private String regimen;
        private List<String> responsabilidades;
        private Boolean agenteRetenedor;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Auditoria {
        private String fechaCreacion;
        private String usuarioCreacion;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class FormaPago {
        /** CONTADO | CREDITO_DIAS | CREDITO_MESES | CUOTAS */
        private String tipoFormaPago;
        private Integer diasCredito;
        private Integer numeroCuotas;
        private Integer mesesPlazo;
        /** Meses del año (1=Enero … 12=Diciembre) en que aplica el calendario de pagos. */
        private List<Integer> mesesPago;
    }
}
