package co.com.datacom.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "jac")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class Jac extends Transversal implements Serializable {

    private static final long serialVersionUID = 1L;

    @OneToOne
    @JoinColumn(name = "tipo_id", referencedColumnName = "id")
    private Parametro tipo;

    @Column(name = "email")
    private String email;

    @Column(name = "tienePersoneriaJuridica")
    private Boolean tienePersoneriaJuridica;

    @Column(name = "no_personeria_juridica")
    private Integer noPersoneriaJuridica;

    @Column(name = "personeria_juridica_otorgada_por")
    private String personeriaJuridicaOtorgadaPor;

    @Column(name = "fecha_expedicion_personaria")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate fechaExpedicionPersoneria;

    @Column(name = "tiene_rut")
    private Boolean tieneRut;

    @Column(name = "no_rut")
    private Integer noRut;

    @Column(name = "fecha_expedicion_rut")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate fechaExpedicionRut;

    @Column(name = "tiene_ruc")
    private Boolean tieneRuc;

    @Column(name = "no_ruc")
    private Integer noRuc;

    @Column(name = "fecha_expedicion_ruc")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate fechaExpedicionRuc;

    @Column(name = "tiene_autoreconocimiento")
    private Boolean tieneAutoreconocimiento;

    @Column(name = "autoreconocimiento_expedido_por")
    private Integer autorecocimientoExpedidoPor;

    @Column(name = "fecha_expedicion_autoreconocimiento")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate fechaExpedicionAutoreconocimiento;

    @OneToOne
    @JoinColumn(name = "tipo_identificacion_representante_legal_id", referencedColumnName = "id")
    private Parametro tipoIdentificacionRepresentanteLegal;

    @Column(name = "no_identificacion_representante_legal")
    private String noIdentificacionRepresentanteLegal;

    @Column(name = "fecha_nacimiento")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate fechaNacimiento;

    @Column(name = "genero")
    private String genero;

    @OneToOne
    @JoinColumn(name = "nivel_educativa_id", referencedColumnName = "id")
    private Parametro nivelEducativa;

    @Column(name = "celular")
    private String celular;

    @Column(name = "direccion")
    private String direccion;

    @Column(name = "email_representante_legal")
    private String emailRepresentanteLegal;

    @Column(name = "no_hombres")
    private Integer noHombres;

    @Column(name = "no_mujeres")
    private Integer noMujeres;

    @Column(name = "no_afros")
    private Integer noAfros;

    @Column(name = "no_indigenas")
    private Integer noIndigenas;

    @Column(name = "no_poblacion_discapacitada")
    private Integer noPoblacionDiscapacitada;

    @Column(name = "no_poblacion_entre_14_y_28")
    private Integer noPoblacionEntre14y28;

    @Column(name = "no_hombres_jovenes")
    private Integer noHombresJovenes;

    @Column(name = "no_mujeres_jovenes")
    private Integer noMujeresJovenes;

    @Column(name = "nit", length = 15)
    private String nit;

    @Column(name = "nombre", length = 150)
    private String nombre;

    @Column(name = "representante_legal", length = 150)
    private String representanteLegal;

    @Column(name = "necesidad_capacitacion")
    private Boolean necesidadCapacitacion;
	
	@Column(name = "area_influencia")
    private Boolean areaInfluencia;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "comunidad_id")
    private Comunidad comunidad;
    @Column(name = "fecha_actualizacion_jac")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate fechaActualizacionJac;

}
