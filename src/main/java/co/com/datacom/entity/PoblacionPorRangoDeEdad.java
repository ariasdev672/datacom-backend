package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "poblancion_por_rango_de_edad")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class PoblacionPorRangoDeEdad extends Transversal implements Serializable {
    @Column(name = "ano")
    private String ano;
    @Column(name = "de_0_a_4_anos")
    private Integer de0A4Anos;
    @Column(name = "de_5_a_9_anos")
    private Integer de5A9Anos;
    @Column(name = "de_10_a_14_anos")
    private Integer de10A14Anos;
    @Column(name = "de_15_a_19_anos")
    private Integer de15A19Anos;
    @Column(name = "de_20_a_24_anos")
    private Integer de20A24Anos;
    @Column(name = "de_25_a_29_anos")
    private Integer de25A29Anos;
    @Column(name = "de_30_a_34_anos")
    private Integer de30A34Anos;
    @Column(name = "de_35_a_39_anos")
    private Integer de35A39Anos;
    @Column(name = "de_40_a_44_anos")
    private Integer de40A44Anos;
    @Column(name = "de_45_a_49_anos")
    private Integer de45A49Anos;
    @Column(name = "de_50_a_54_anos")
    private Integer de50A54Anos;
    @Column(name = "de_55_a_59_anos")
    private Integer de55A59Anos;
    @Column(name = "de_60_a_64_anos")
    private Integer de60A64Anos;
    @Column(name = "de_65_a_69_anos")
    private Integer de65A69Anos;
    @Column(name = "de_70_a_74_anos")
    private Integer de70A74Anos;
    @Column(name = "de_75_a_79_anos")
    private Integer de75A79Anos;
    @Column(name = "mayor_a_80_anos")
    private Integer mayorA80Anos;
    
    @Column(name = "fuente", nullable = true, length = 255)
    private String fuente;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;

}
