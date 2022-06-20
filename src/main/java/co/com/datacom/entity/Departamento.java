package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;


@Entity
@Table( name = "departamento")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString
public class Departamento extends Transversal implements Serializable  {
    private static final long serialVersionUID = 1L;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name="codigo", nullable= false, length=20)
    private String codigo;
    
    @Column(name="nombreDepartamento", nullable= false, length=200)
    private String nombreDepartamento;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name="pais_id", nullable=false)
    private Pais pais;
}
