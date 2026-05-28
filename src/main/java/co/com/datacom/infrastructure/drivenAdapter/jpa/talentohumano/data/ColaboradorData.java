package co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Calendar;

@Entity
@Table(name = "colaboradores")
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class ColaboradorData extends AuditField {

    // 1. Identificación del cargo
    @Column(name = "nombre_cargo")
    private String nombreCargo;

    @Column(name = "codigo_cargo")
    private String codigoCargo;

    @Column(name = "area_departamento")
    private String areaDepartamento;

    @Column(name = "nivel_jerarquico")
    private String nivelJerarquico;

    // 2. Información Personal
    @Column(name = "nombre_completo")
    private String nombreCompleto;

    @Column(name = "tipo_documento")
    private String tipoDocumento;

    @Column(name = "numero_documento")
    private String numeroDocumento;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_nacimiento")
    private Calendar fechaNacimiento;

    @Column(name = "genero")
    private String genero;

    @Column(name = "nacionalidad")
    private String nacionalidad;

    // 3. Datos de contacto
    @Column(name = "telefono")
    private String telefono;

    @Column(name = "correo_electronico")
    private String correoElectronico;

    @Column(name = "direccion_residencia")
    private String direccionResidencia;

    // 4. Información Laboral
    @Column(name = "id_puesto_trabajo")
    private String idPuestoTrabajo;

    @Column(name = "cargo_asignado")
    private String cargoAsignado;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_ingreso")
    private Calendar fechaIngreso;

    @Column(name = "tipo_contrato")
    private String tipoContrato;

    @Column(name = "salario")
    private Double salario;

    @Column(name = "estado")
    private String estado;

    // 5. Formación y Experiencia
    @Column(name = "nivel_educativo")
    private String nivelEducativo;

    @Column(name = "profesion")
    private String profesion;

    @Column(name = "experiencia_laboral", columnDefinition = "TEXT")
    private String experienciaLaboral;

    @Column(name = "url_certificado_pdf")
    private String urlCertificadoPdf;

    // 6. Información administrativa
    @Column(name = "eps")
    private String eps;

    @Column(name = "fondo_pension")
    private String fondoPension;

    @Column(name = "arl")
    private String arl;
}
