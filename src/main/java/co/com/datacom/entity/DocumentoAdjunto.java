package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "documentos_adjuntos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString
public class DocumentoAdjunto extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String nombre;
	
	private Long tamanio;
	
	private String contentType;
	
	@Column(name="nombre_original", nullable= false, length=150)
	private String nombreOriginal;

}
