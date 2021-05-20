package co.com.datacom.entity;

import lombok.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "seguridad")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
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
    private Double otrosDelitos;

}
