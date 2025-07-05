package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ico_detalle_autoevaluacion")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class IcoDetalleAutoevaluacion extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluacion_id")
    private IcoEvaluacion evaluacion;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@JsonIgnoreProperties(value = {"indicadores"})
    @ManyToOne
    @JoinColumn(name = "indicador_id")
    private IcoIndicador indicador;
	
	@Column(name = "calificacion")
    private int calificacion;

    @Column(name = "descripcion_calificacion", length = 150)
    private String descripcionCalificacion;

}
