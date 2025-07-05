package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "integrante_comite_emergencia")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class IntegrantesComiteEmergencia extends DatosPersonales{
    @OneToOne
    @JoinColumn(name="tipo_cargo_id", referencedColumnName = "id", nullable=true)
    private Parametro tipoCargo;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name="id_comite_emergencia", referencedColumnName = "id", nullable=true)
    private  ComiteEmergencia comiteEmergencia;
}
