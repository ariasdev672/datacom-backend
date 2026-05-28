package co.com.datacom.infrastructure.entryPoint.web.talentohumano.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ColaboradorDTO {
    private String id;
    
    // 1. Identificación del cargo
    private String nombreCargo;
    private String codigoCargo;
    private String areaDepartamento;
    private String nivelJerarquico;
    
    // 2. Información Personal
    private String nombreCompleto;
    private String tipoDocumento;
    private String numeroDocumento;
    private String fechaNacimiento; // ISO-8601 String
    private String genero;
    private String nacionalidad;
    
    // 3. Datos de contacto
    private String telefono;
    private String correoElectronico;
    private String direccionResidencia;
    
    // 4. Información Laboral
    private String cargoAsignado;
    private String fechaIngreso; // ISO-8601 String
    private String tipoContrato;
    private String estado;
    
    // 5. Formación y Experiencia
    private String nivelEducativo;
    private String profesion;
    private String experienciaLaboral;
    private String urlCertificadoPdf;
    
    // 6. Información administrativa
    private String eps;
    private String fondoPension;
    private String arl;
}
