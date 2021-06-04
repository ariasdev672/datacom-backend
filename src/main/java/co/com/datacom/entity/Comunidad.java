package co.com.datacom.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "comunidad")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class Comunidad extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@ManyToOne
    @JoinColumn(name="municipio_id", nullable=false)
    private Municipio municipio;
	
	@Column(name="codigoDane", nullable= false, length=10)
    private String codigoDane;
	
	@Column(name="nombre_comunidad", nullable= false, length=120)
    private String nombreComunidad;
	
	@ManyToOne
    @JoinColumn(name="tipo_comunidad_id", nullable=false)
    private Parametro tipoComunidad;

}
