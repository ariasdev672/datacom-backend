package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InfraestructuraSalud extends Transversal {

    @OneToOne
    private Parametro tipoInfraestructura;
    @Column(name = "area_construida")
    private Double areaConstruida;
    @Column(name = "area_total")
    private Double areaTotal;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "celular")
    private String celular;
    @Column(name = "radio_telefono")
    private String radioTelefono;

}
