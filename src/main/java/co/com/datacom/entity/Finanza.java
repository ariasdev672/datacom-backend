package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "finanza_municipales")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Finanza extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@OneToOne
    @JoinColumn(name = "tipo_indicador_finanza_id", referencedColumnName = "id", nullable = false)
    private Parametro tipoIndicadorFinanza; 	
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;    
        
    @Column(name = "valor")
    private Double valor;
    
    @Column(name = "periodo")
    private String periodo;
    
    @Column(name = "observacion")
    private String observacion;

}
