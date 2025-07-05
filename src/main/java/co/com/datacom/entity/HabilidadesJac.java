package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "habilidades_jac")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class HabilidadesJac extends Transversal implements Serializable {

    @ManyToOne
    @JoinColumn(name = "jac_id", referencedColumnName = "id")
    private Jac jac;
    
    @OneToOne
    @JoinColumn(name = "tema_capacitacion_id")
    private Parametro temaCapacitacion;
    
    @Column(name = "entidad_que_capacita")
    private String entidadQueCapacita;
}
