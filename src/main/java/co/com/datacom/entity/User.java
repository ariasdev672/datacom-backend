package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class User extends Transversal implements Serializable {
    @Column(name = "username", unique = true)
    private String username;
    @Column(name = "password")
    private String password;
    @OneToOne
    @JoinColumn(name = "tercero_id", nullable = false)
    private Tercero tercero;

    @ManyToMany
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"),
            uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "role_id"})}
    )
    private List<Role> roles;
    @Column(name = "tenant")
    private String tenant;

    public String getEmail(){
        String email = "";
        if (tercero != null) {
            email = tercero.getEmail();
        }
        return email;
    }

    public String getNombreTercero(){
        String nombre = "";
        if (tercero != null) {
            nombre = tercero.getPrimerNombre() + " " + tercero.getSegundoNombre() + " " + tercero.getPrimerApellido() + " " + tercero.getSegundoApellido();
        }
        return nombre;
    }
}
