package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Organizaciones extends Transversal implements Serializable {
    @OneToOne
    @JoinColumn(name = "id_organizacion", referencedColumnName = "id", nullable = false)
    private Parametro idOrganizacion;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "tipo_actividad")
    private String tipoActividad;
    @Column(name = "contacto")
    private String contacto;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "correo")
    private String correo;
    @Column(name = "direccion")
    private String direccion;
}
