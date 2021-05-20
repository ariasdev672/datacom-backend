package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "participacion")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class Participacion extends Transversal implements Serializable {

    @Column(name = "censo_electoral")
    private String censoElectoral;
    @Column(name = "porcentaje_de_participacion_electoral")
    private Double porcentajeDeParticipacionElectroral;
    @Column(name = "total_votos_alcalde")
    private Integer totalVotosAlcalde;
    @Column(name = "porcentaje_votos")
    private Double porcentajeVotos;
    @Column(name = "juntas_de_accion_comunal")
    private String juntasDeAccionComunal;
}
