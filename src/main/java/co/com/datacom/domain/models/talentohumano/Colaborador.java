package co.com.datacom.domain.models.talentohumano;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Calendar;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Colaborador {
    private String id;
    
    // 1. Identificación del cargo
    private String nombreCargo;
    private String codigoCargo;
    private String areaDepartamento;
    private String nivelJerarquico; // Operativo, Tactico, Estrategico
    
    // 2. Información Personal
    private String nombreCompleto;
    private String tipoDocumento;
    private String numeroDocumento;
    private Calendar fechaNacimiento;
    private String genero;
    private String nacionalidad;
    
    // 3. Datos de contacto
    private String telefono;
    private String correoElectronico;
    private String direccionResidencia;
    
    // 4. Información Laboral
    private String idPuestoTrabajo;
    private String cargoAsignado;
    private Calendar fechaIngreso;
    private String tipoContrato;
    private Double salario;
    private String estado; // Activo, Inactivo
    
    // 5. Formación y Experiencia
    private String nivelEducativo;
    private String profesion;
    private String experienciaLaboral;
    private String urlCertificadoPdf;
    
    // 6. Información administrativa
    private String eps;
    private String fondoPension;
    private String arl;

    // Metadatos
    private Calendar createdAt;
    private Calendar updatedAt;
}
