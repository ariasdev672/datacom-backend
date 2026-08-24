package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

@Entity
@Table(name = "tercero")
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Tercero extends Transversal {
    @ManyToOne
    @JoinColumn(name = "id_tipo_identificacion")
    private Parametro tipoIdentificacion;
    @Column(name = "identificacion")
    private String identificacion;
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Column(name = "codigo_pais")
    private String codigoPais;
    
    @ManyToOne
    @JoinColumn(name="departamento_id", nullable=false)
    private Departamento departamento;
    
//    @Column(name = "ciudad")
//    private Municipio ciudad;
    
    @ManyToOne
    @JoinColumn(name="ciudad_id", nullable=false)
    private Municipio ciudad;
    
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "email")
    private String email;
}
