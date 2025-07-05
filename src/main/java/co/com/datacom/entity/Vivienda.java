package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "vivienda")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class Vivienda  extends Transversal implements Serializable {
    @Column(name = "numero_de_vivienda_urbanas")
    private Integer numeroDeViviendasUrbanas;
    @Column(name = "numero_de_vivienda_rurales")
    private Integer numeroDeViviendasRurales;
    @Column(name = "numero_de_hogares_urbanos")
    private Integer numeroDeHogaresUrbanos;
    @Column(name = "numero_de_hogares_rurales")
    private Integer numeroDeHogaresRurales;
    @Column(name = "deficit_cuantitativo")
    private Double deficitCuantitativo;
    @Column(name = "deficit_cualitativo")
    private Double deficitCualitativo;
    
    @Column(name = "fuente", nullable = true, length = 255)
    private String fuente;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=false)
    private Encuesta encuesta;
    

}
