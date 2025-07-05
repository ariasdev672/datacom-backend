package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.*;

@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AtencionPoblacionInfantil extends Transversal{
    @OneToOne
    @JoinColumn(name = "id_tipo_programa", referencedColumnName = "id", nullable = false)
    private Parametro tipoPrograma;

    @Column(name = "no_hogares")
    private Integer noHogares;

    @Column(name = "no_nina")
    private Integer noNina;

    @Column(name = "no_nino")
    private Integer noNino;

    @ManyToOne
    @JoinColumn(name="id_encuesta", nullable=false)
    private Encuesta encuesta;
}
