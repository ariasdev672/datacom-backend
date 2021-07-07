package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "rol")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Rol extends Transversal implements Serializable {
    @Column(name = "nombre")
    private String nombre;
    @ManyToMany(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
    @JoinTable( name = "rol_modulos",
            joinColumns = {@JoinColumn(name = "Rol_id")},
            inverseJoinColumns = {@JoinColumn(name = "modulos_id")})
    private List<Modulos> modulos;
}
