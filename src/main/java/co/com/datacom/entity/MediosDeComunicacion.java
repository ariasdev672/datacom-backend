package co.com.datacom.entity;


import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "medios_de_comunicacion")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class MediosDeComunicacion extends Transversal implements Serializable {

    @Column(name = "medios_periodisticos_locales")
    private Boolean MedioPeriodisticosLocales;
    @Column(name = "nombre_periodico")
    private String nombrePeriodico;
    @Column(name = "nombre_contacto_periodico")
    private String nombreContactoPeriodico;

}
