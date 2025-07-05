package co.com.datacom.entity;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
@Entity
@Table(name = "integrantes_hogar")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class Integrante extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
    @Column(name = "no_orden")
    private Integer noOrden;
    
    @OneToOne
    @JoinColumn(name = "id_tipo_documento", referencedColumnName = "id", nullable = true)
    private Parametro tipoDocumento;
    
    @Column(name = "no_documento", nullable = true, length = 25)
    private String noDocumento;
    
    @Column(name = "nombre", nullable = true, length = 100)
    private String nombre;
    
    @Column(name = "primer_apellido", nullable = true, length = 50)
    private String primerApellido;
    
    @Column(name = "segundo_apellido", nullable = true, length = 50)
    private String segundoApellido;
    
    @Column(name = "fecha_nacimiento", nullable = true, length = 15)
    private String fechaNacimiento;
    
    @OneToOne
    @JoinColumn(name = "id_nivel_educativo", referencedColumnName = "id", nullable = true)
    private Parametro nivelEducativo;
    
    @OneToOne
    @JoinColumn(name = "id_etnia", referencedColumnName = "id", nullable = true)
    private Parametro etnia;
    
    @OneToOne
    @JoinColumn(name = "sexo", referencedColumnName = "id", nullable = true)
    private Parametro sexo;
    
    @Column(name = "edad_al_encuestar")
    private Integer edad;
    
    @OneToOne
    @JoinColumn(name = "id_ocupacion", referencedColumnName = "id", nullable = true)
    private Parametro ocupacion;
    
    @OneToOne
    @JoinColumn(name = "id_seguridad_social", referencedColumnName = "id")
    private Parametro seguridadSocial;
    
    @OneToOne
    @JoinColumn(name = "id_nivel_ingreso", referencedColumnName = "id")
    private Parametro nivelIngreso;
    
    @Column(name = "discapacidad_visual", columnDefinition = "boolean default false")
    private Boolean discapacidadVisual;
    
    @Column(name = "discapacidad_mental", columnDefinition = "boolean default false")
    private Boolean discapacidadMental;
    
    @Column(name = "discapacidad_fisica", columnDefinition = "boolean default false")
    private Boolean discapacidadFisica;
    
    @Column(name = "discapacidad_auditiva", columnDefinition = "boolean default false")
    private Boolean discapacidadAuditiva;
    
    @Column(name = "discapacidad_no_presenta", columnDefinition = "boolean default false")
    private Boolean discapacidadNoPresenta;
    
    @Column(name = "programa_familias_en_accion", columnDefinition = "boolean default false")
    private Boolean programaFamiliasEnAccion;
    
    @Column(name = "programa_desplazado_victima", columnDefinition = "boolean default false")
    private Boolean programaDesplazadoVictima;
    
    @Column(name = "programa_jovenes_en_accion", columnDefinition = "boolean default false")
    private Boolean programaJovenesEnAccion;
    
    @Column(name = "programa_ingreso_solidario", columnDefinition = "boolean default false")
    private Boolean programaIngresoSolidario;
    
    @Column(name = "programa_adulto_mayor", columnDefinition = "boolean default false")
    private Boolean programaAdultoMayor;    
    
    @OneToOne
    @JoinColumn(name = "id_parentesco_jefe_de_hogar", referencedColumnName = "id")
    private Parametro parentescoJefeDeHogar;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "encuesta_id")
    private Encuesta encuesta;
    
}
