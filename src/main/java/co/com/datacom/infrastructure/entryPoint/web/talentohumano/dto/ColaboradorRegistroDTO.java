package co.com.datacom.infrastructure.entryPoint.web.talentohumano.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ColaboradorRegistroDTO {
    private String idPuestoTrabajo;
    private InformacionBasica informacionBasica;
    private Contacto contacto;
    private InformacionLaboral informacionLaboral;
    private Auditoria auditoria;

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class InformacionBasica {
        private String tipoDocumento;
        private String numeroDocumento;
        private String nombres;
        private String apellidos;
        private String fechaNacimiento;
        private String genero;
        private String estadoCivil;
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
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class InformacionLaboral {
        private String fechaIngreso;
        private String tipoContrato;
        private Double salario;
        private String estado;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Auditoria {
        private String fechaCreacion;
        private String usuarioCreacion;
    }
}
