package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Usuario  extends Transversal implements Serializable  {
    @Column(name = "nombre", unique = true)
    private String userName;
    @Column(name = "contrasena")
    private String password;
    @OneToOne
    private Tercero tercero;
    @ManyToOne
    private Rol rol;

}
