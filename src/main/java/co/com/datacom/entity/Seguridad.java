package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "seguridad")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class Seguridad extends Transversal implements Serializable {
    @Column(name = "ano")
    private String ano;
    @Column(name = "homicidios_por_ano")
    private Integer homicidiosPorAno;
    @Column(name = "tasa_homicidios")
    private Double tasaHomicidios;
    @Column(name = "poblacion_victima_del_conflicto")
    private Double poblacionVictimaDelConflicto;
    @Column(name = "otros_delitos")
    private String otrosDelitos;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
}
