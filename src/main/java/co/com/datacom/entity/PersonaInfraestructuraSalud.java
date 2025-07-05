package co.com.datacom.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

@Entity
@Table(name = "personal_infrasalud")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class PersonaInfraestructuraSalud extends DatosPersonales {

    @OneToOne
    @JoinColumn(name="id_cargo", referencedColumnName = "id", nullable=true)
    private Parametro cargo;

    @ManyToOne
    @JoinColumn(name = "id_infraestructura_salud")
    private InfraestructuraSalud infraestructuraSalud;


}
