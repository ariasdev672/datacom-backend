package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AdministracionPublica extends Transversal implements Serializable {

    @OneToOne
    @JoinColumn(name = "id_gabinete", referencedColumnName = "id", nullable = false)
    private Parametro idGabinete;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "correo")
    private String correo;
}
