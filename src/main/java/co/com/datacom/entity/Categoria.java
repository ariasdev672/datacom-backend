package co.com.datacom.entity;

import java.io.Serializable;

import co.com.datacom.validators.NoHtml;
import co.com.datacom.validators.NoInjection;
import co.com.datacom.validators.TextoSimple;
import co.com.datacom.validators.TextoValido;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.validation.annotation.Validated;

@Entity
@Table(name = "categorias")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@Validated
public class Categoria extends Transversal implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@TextoSimple(message = "El codigo debe contener solo texto simple!!")
	@Column(name="codigo", nullable= true, length=5)
	private String codigo;

	//@NoInjection(message = "La descripción no puede contener caracteres peligrosos!")
	@NotBlank
	@NoHtml(message = "No HTML")
	@Column(name="descripcion", nullable= true, length=45)
	private String descripcion;

}
