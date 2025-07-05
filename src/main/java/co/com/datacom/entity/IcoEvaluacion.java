package co.com.datacom.entity;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "ico_evaluacion")
@AllArgsConstructor
@Getter
@Setter
@ToString
public class IcoEvaluacion extends Transversal implements Serializable  {
	
	private static final long serialVersionUID = 1L;	
	
	public IcoEvaluacion() {
		this.indicadores = new ArrayList<>();
	}

	@ManyToOne
	@JoinColumn(name="tipo_estudio_id", nullable=false)
	private Parametro tipoEstudio;

	@ManyToOne
    @JoinColumn(name="jac_id", nullable=true)
    private Jac jac;
	
	@Column(name = "descripcion" , nullable = true)
    private String descripcion;

	@Column(name = "fecha_aplicacion" , nullable = true)
	private LocalDate fechaAplicacion;

	@Column(name = "encuestador" , nullable = true)
	private String encuestador;

	@Column(name = "observaciones")
	private String observaciones;
	
//	@JsonIgnoreProperties(value = {"indicador"}, allowSetters = true)
	@OneToMany(mappedBy = "evaluacion",fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	List<IcoDetalleAutoevaluacion> indicadores;
	
	public void setIndicadores(List<IcoDetalleAutoevaluacion> indicadores) {
		indicadores.forEach(this::addIndicador);
	}
	
	public void addIndicador(IcoDetalleAutoevaluacion indicador) {
		this.indicadores.add(indicador);
		indicador.setEvaluacion(this);
	}
	
	@Transient
    private String calificacion;
	
	public String getCalificacion() {	
		float calificacionIco = 0;
		float acumulador = 0;
		float totalIndicadores = this.getIndicadores().size();
		for (IcoDetalleAutoevaluacion icoDetalleAutoevaluacion : this.getIndicadores()) {
			icoDetalleAutoevaluacion.getIndicador().getTema();
			acumulador += icoDetalleAutoevaluacion.getCalificacion();
		}
		if(totalIndicadores > 0) {
			calificacionIco = acumulador/totalIndicadores;
		}
		DecimalFormat df = new DecimalFormat("###.##");
		return df.format(calificacionIco);
	}

}
