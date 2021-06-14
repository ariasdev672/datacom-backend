package co.com.datacom.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ico_plan_trabajo")
@AllArgsConstructor
@Getter
@Setter
public class IcoPlanTrabajo extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	
	
	public IcoPlanTrabajo() {		
		this.detalle = new ArrayList<>();
	}

	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
	
	@Column(name = "titulo", length=150)
    private String titulo;
	
	@Column(name = "observacion", length=250)
    private String observacion;
	
	@OneToMany(mappedBy="plan", cascade= {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE}, fetch=FetchType.LAZY, orphanRemoval= true)
	private List<IcoPlanTrabajoDetalle> detalle;

}
