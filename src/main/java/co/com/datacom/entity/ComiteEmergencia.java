package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;

@Entity
@Table(name = "comite_emergencia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ComiteEmergencia extends Transversal {
    @Column(name = "nombre_comite")
    private String nombreComite;
    @OneToOne
    @JoinColumn(name = "id_encuesta", referencedColumnName = "id", nullable = false)
    private Encuesta encuesta;
}
