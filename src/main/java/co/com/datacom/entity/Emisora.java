package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "economia_propia_marca")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class Emisora extends Transversal implements Serializable {

    @OneToOne
    private Parametro tipoEmisora;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "veredas")
    private String veredas;
    @Column(name = "nombre_contacto")
    private String nombreContacto;

}
