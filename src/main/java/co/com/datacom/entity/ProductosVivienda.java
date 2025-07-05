package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "productos_vivienda")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ProductosVivienda extends Transversal implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@OneToOne
    @JoinColumn(name="producto_id", referencedColumnName = "id", nullable=true)
    private Parametro producto;
	
	@Column(name = "cantidad")
    private String cantidad;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "encuesta_id")
    private Encuesta encuesta;

}
