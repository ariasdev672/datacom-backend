package co.com.datacom.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "jac")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class Jac extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "nit", length=15)
    private String nit;
	
	@Column(name = "nombre", length=150)
    private String nombre;
	
	@Column(name = "representante_legal", length=150)
    private String representanteLegal;
	
	@Column(name = "area_influencia")
    private Boolean areaInfluencia;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "comunidad_id")
    private Comunidad comunidad;

}
