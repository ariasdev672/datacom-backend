package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "junta_directiva_jac")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class JuntaDirectivaJac  extends Transversal implements Serializable {
    @ManyToOne
    @JoinColumn(name = "jac_id", referencedColumnName = "id")
    private Jac jac;

    @OneToOne
    @JoinColumn(name = "tipo_id", referencedColumnName = "id")
    private Parametro tipo;

    @OneToOne
    @JoinColumn(name = "cargo_id", referencedColumnName = "id")
    private Parametro cargo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "primer_apellido")
    private String primerApellido;

    @Column(name = "segundo_apellido")
    private String segundoApellido;

    @Column(name = "no_documento_identificacion")
    private String noDocumentoIdentificacion;

    @Column(name = "email")
    private String email;

    @Column(name = "celular")
    private String celular;
}
