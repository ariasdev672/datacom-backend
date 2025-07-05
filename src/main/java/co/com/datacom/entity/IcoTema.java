package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ico_tema")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class IcoTema extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "descripcion", length=150)
    private String descripcion;
	
	@Column(name = "porcentaje", length=150)
    private Double porcentaje;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "subarea_id")
    private IcoSubarea subarea;

}
