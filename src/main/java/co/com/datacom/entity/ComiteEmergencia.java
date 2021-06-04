package co.com.datacom.entity;

import javax.persistence.*;

@Entity
@Table(name = "comite_emergencia")
public class ComiteEmergencia extends Transversal {
    @Column(name = "nombre_comite")
    private String nombreComite;
    @OneToOne
    @JoinColumn(name = "id_encuesta", referencedColumnName = "id", nullable = false)
    private Encuesta encuesta;
}
