package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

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
//    @OneToOne
//    @JoinColumn(name = "id_frecuencia_servicio")
//    private Parametro frecuenciaServicio;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "id_infraestructura_salud")
    private  InfraestructuraSalud infraestructuraSalud;
}
