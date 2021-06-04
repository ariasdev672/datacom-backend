package co.com.datacom.entity;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

public class IntegrantesComiteEmergencia extends DatosPersonales{
    @OneToOne
    @JoinColumn(name="tipo_cargo_id", referencedColumnName = "id", nullable=true)
    private Parametro tipoCargo;

    @ManyToOne
    @JoinColumn(name="id_comite_emergencia", referencedColumnName = "id", nullable=true)
    private  ComiteEmergencia comiteEmergencia;
}
