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
@Table(name = "ico_indicador")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class IcoIndicador extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "descripcion", length=150)
    private String descripcion;
	
	@Column(name = "porcentaje", length=150)
    private Double porcentaje;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "tema_id")
    private IcoTema tema;

}
