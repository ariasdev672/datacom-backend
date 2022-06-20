package co.com.datacom.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ico_plan_trabajo_detalle")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class IcoPlanTrabajoDetalle extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="plan_trabajo_id")
    private IcoPlanTrabajo plan;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name="indicador_id", referencedColumnName = "id", nullable=false)
    private IcoIndicador indicador;
	
	@OneToOne
    @JoinColumn(name = "cargo_id", referencedColumnName = "id", nullable = true)
    private Parametro cargo;
	
	@Column(name = "calificacion")
    private int calificacion;
	
	@Column(name = "actividad", length=250)
    private String actividad;
	
	@Column(name = "responsable", length=150)
    private String responsable;
	
	@Column(name = "fecha_vencimiento", length=30)
    private String fecha_vencimiento;

}
