package co.com.datacom.parametrizacion.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import co.com.datacom.entity.Parametro;
import co.com.datacom.entity.Transversal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

//@Entity
//@Table(name = "params_personas")
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Persona extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Parametro tipoNuip;
	private String nuip;
	private String nombre;
	private String primerApellido;
	private String segundoApellido;
	private String fechaNacimiento;
	private Parametro genero;
	private Parametro nivelEducativo;
	private String celular;
	private String direccion;
	private String email;
	
	public String getNombreCompleto() {
		return String.format("%s %s %s",
				getNombre(), getPrimerApellido(),
				getSegundoApellido());
	}
	

}
