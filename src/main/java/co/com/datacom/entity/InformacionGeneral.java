package co.com.datacom.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "informacion_general")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class InformacionGeneral  extends Transversal implements Serializable {
	@JsonProperty(access = Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name = "id_municipio", referencedColumnName = "id", nullable = true)
    private Municipio municipio;
@Column(name = "region")
private String region;
@Column(name = "extension")
private String extension;
@Column(name = "limite_norte")
private String limiteNorte;
@Column(name = "limite_sur")
private String limiteSur;
@Column(name = "limite_oriente")
private String limiteOriente;
@Column(name = "limite_occiendente")
private String limiteOccidente;
@Column(name = "composicion")
private String composicion;
@Column(name = "gentilicio")
private String gentilicio;
@Column(name = "altitud")
private String altitud;
@Column(name = "fecha_fundacion")
private Date fechaFundacion;
@Column(name = "categoria")
private String categoria;
@Column(name = "emblema")
private String emblema;
@Column(name = "personaje_representativo")
private String personajeRepresentativo;
@Column(name = "poblacion_urbana")
private Integer poblacionUrbana;
@Column(name = "poblacion_rural")
private Integer poblacionRural;
@Column(name = "no_hombres")
private Integer noHombres;
@Column(name = "no_mujeres")
private Integer noMujeres;
@Column(name = "no_indigenas")
private Integer noIndigenas;
@Column(name = "no_afro")
private Integer noAfro;
@Column(name = "tasa_fecundidad")
private String tasaFecundidad;
@Column(name = "tasa_natalidad")
private String tasaNatalidad;
@Column(name = "densidad")
private Integer densidad;



}
