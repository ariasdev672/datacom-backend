package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "nivel_generencial")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
@Getter
@Setter
public class NivelGerencial  extends Transversal  implements Serializable{

    @ManyToOne
    @JoinColumn(name = "jac_id", referencedColumnName = "id")
    private Jac jac;
    @Column(name = "frecuencia_reuniones_directivas")
    private String frecuenCiaReunionesDirectivas;
    @Column(name = "tiempo_junta_directiva")
    private Integer tiempoJuntaDirectiva;
    @Column(name = "anios_permanencia_directiva")
    private String aniosPermanenciaDirectiva;
    @Column(name = "frecuencia_reunion_socios")
    private String frecuenciaReunionSocios;
    @Column(name = "fecha_ultima_asamblea")
    private LocalDate fechaUltimaAsamblea;
    @Column(name = "no_socios_asistentes")
    private Integer noSociosAsistentes;
    @Column(name= "no_dignatarios_computacion")
    private Integer noDignatariosComputacion;
    @Column(name="tiene_plan_veredal")
    private Boolean tienePlanVeredal;
    @Column(name="tiene_plan_accion")
    private Boolean tienePlanAccion;
}
