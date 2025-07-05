package co.com.datacom.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "ico_indicador_respuestas")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class IcoIndicadorRespuesta extends Transversal implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "descripcion", length=150)
    private String descripcion;

    @Column(name = "valoracion")
    private Integer valoracion;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "indicador_id")
    private IcoIndicador indicador;
}
