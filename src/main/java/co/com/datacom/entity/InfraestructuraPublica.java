package co.com.datacom.entity;

import lombok.*;
import lombok.extern.apachecommons.CommonsLog;

import javax.persistence.*;
import java.io.Serializable;


@Entity
@Table(name = "infraestructura_publica")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InfraestructuraPublica extends Transversal implements Serializable {

    @OneToOne
    @JoinColumn(name = "id_tipoInfraestructura", referencedColumnName = "id", nullable = false)
    private Parametro tipoInfraestructura;
    @Column(name = "correo")
    private String correo;
    @Column(name = "telefono")
    private String telefono;
}
