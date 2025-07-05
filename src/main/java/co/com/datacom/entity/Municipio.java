package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;


@Entity
@Table(name = "municipio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString
public class Municipio  extends Transversal implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name="codigoDane", nullable= false, length=20)
    private String codigoDane;

    @Column(name="codigoSucursal", nullable= true, length=20)
    private String codigoSucursal;
    
    @Column(name="nombreMunicipio", nullable= false, length=20)
    private String nombreMunicipio;
    
    @ManyToOne
    @JoinColumn(name="departamento_id", nullable=false)
    private Departamento departamento;

}
