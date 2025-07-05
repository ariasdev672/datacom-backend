package co.com.datacom.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.Valid;
import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;
import org.springframework.validation.annotation.Validated;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "parametro")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
@Validated
public class Parametro extends Transversal implements Serializable {
    
	private static final long serialVersionUID = 1L;
    
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@Column(name="codigo", nullable= true, length=10)
    private String codigo;
	
    @Column(name="nombre", nullable= false, length=200)
    private String nombre;
    
    @ManyToOne
    @JoinColumn(name="idCategoria", nullable=false)
    @Valid
    private Categoria categoria;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "datosAdicionales" ,columnDefinition = "blob" , nullable = true)
    private String datoAdicional;
    
}
