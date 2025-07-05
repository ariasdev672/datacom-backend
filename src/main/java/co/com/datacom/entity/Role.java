package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Role extends Transversal implements Serializable {
    @Column(name = "nombre")
    private String nombre;
    /*@ManyToMany(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    @JoinTable( name = "rol_modulos",
            joinColumns = {@JoinColumn(name = "Rol_id")},
            inverseJoinColumns = {@JoinColumn(name = "modulos_id")})
    private List<Modulos> modulos;*/
}
