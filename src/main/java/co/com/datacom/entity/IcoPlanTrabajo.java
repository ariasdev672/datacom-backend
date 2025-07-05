package co.com.datacom.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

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
	@ManyToOne
    @JoinColumn(name="jac_id", nullable=true)
    private Jac jac;
	@Column(name = "titulo", length=150)
    private String titulo;
	@Column(name = "observacion", length=250)
    private String observacion;
	@OneToMany(mappedBy = "plan",fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	List<IcoPlanTrabajoDetalle> detalle;
	public void setDetalle(List<IcoPlanTrabajoDetalle> plan) {
		plan.forEach(this::addDetalle);
	}
	public void addDetalle(IcoPlanTrabajoDetalle planDetalle) {
		this.detalle.add(planDetalle);
		planDetalle.setPlan(this);
	}
}
