package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "servicios_infrasalud")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ServicioInfraestructuraSalud extends Transversal{
    @OneToOne
    @JoinColumn(name = "id_tipo_servicio")
    private Parametro tipoServicio;
    @OneToOne
    @JoinColumn(name = "id_frecuencia_servicio")
    private Parametro frecuenciaServicio;
    @OneToOne
    @JoinColumn(name = "id_infraestructura_salud")
    private  InfraestructuraSalud infraestructuraSalud;
}
