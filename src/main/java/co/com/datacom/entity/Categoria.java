package co.com.datacom.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "categorias")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class Categoria extends Transversal implements Serializable{
	
	private static final long serialVersionUID = 1L;
		
	@Column(name="codigo", nullable= true, length=5)
	private String codigo;  
	
	@Column(name="descripcion", nullable= true, length=45)
	private String descripcion;

}
