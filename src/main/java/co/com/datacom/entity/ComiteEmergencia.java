package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "comite_emergencia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ComiteEmergencia extends Transversal {
	
    @Column(name = "nombre_comite")
    private String nombreComite;
    
    @OneToMany(mappedBy = "comiteEmergencia")
    private List<IntegrantesComiteEmergencia> integrantesComiteEmergencia;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "id_encuesta", referencedColumnName = "id", nullable = false)
    private Encuesta encuesta;
}
