package co.com.datacom.entity;


import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;


@Entity
@Table(name = "educacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString
public class Educacion extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;

    @Column(name = "ano")
    private String ano;
    @Column(name = "cobertura_neta_transicion")
    private Double coberturaNetaTransicion;
    @Column(name = "cobertura_neta_basica_primaria")
    private Double coberturaNetaBasicaPrimaria;
    @Column(name = "cobertura_neta_basica_secundaria")
    private Double coberturaNetaBasicaSecundaria;
    @Column(name = "cobertura_neta_educacion_media")
    private Double coberturaNetaEducacionMedia;
    @Column(name = "cobertura_neta_total")
    private Double coberturaNetaTotal;
    @Column(name = "cobertura_bruta_transicion")
    private Double coberturaBrutaTransicion;
    @Column(name = "cobertura_bruta_basica_primaria")
    private Double coberturaBrutaBasicaPrimaria;
    @Column(name = "cobertura_bruta_basica_secundaria")
    private Double coberturaBrutaBasicaSecundaria;
    @Column(name = "cobertura_bruta_educacion_media")
    private Double coberturaBrutaEducacionMedia;
    @Column(name = "cobertura_bruta_total")
    private Double coberturaBrutaTotal;
    @Column(name = "tasa_de_analfabetismo")
    private Double tasaDeAnalfabestismo;
    @Column(name = "tasa_de_analfabetismo_urbano")
    private Double tasaDeAnalfabestismoUrbano;
    @Column(name = "tasa_de_analfabetismo_rural")
    private Double tasaDeAnalfabestismoRural;
    @Column(name = "puntaje_promedio_saber_matematica")
    private Double puntajePromedioSaberMatematica;
    @Column(name = "puntaje_promedio_saber_lectura")
    private Double puntajePromedioSaberLectura;
    
    @Column(name = "fuente", nullable = true, length = 255)
    private String fuente;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
}
