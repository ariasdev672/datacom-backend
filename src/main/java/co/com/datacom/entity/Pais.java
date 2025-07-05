package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.io.Serializable;


@Entity
@Table(name = "pais")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Setter
@Getter
@ToString
public class Pais extends Transversal implements Serializable {
    private static final long serialVersionUID = 1L;
    @Column(name="abreviatura", nullable= true, length=10)
    private String abreviatura;
    @Column(name="codigoDian", nullable= true, length=10)
    private String codigoDian;
    @Column(name="codigoInternacional", nullable= true, length=10)
    private String codigoInternacional;
    @Column(name="nombrePais", nullable= true, length=100)
    private String nombrePais;
}
