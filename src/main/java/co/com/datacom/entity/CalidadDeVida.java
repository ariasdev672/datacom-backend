package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;
import java.security.PrivateKey;

@Entity
@Table(name = "calidad_de_vida")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString
public class CalidadDeVida extends Transversal implements Serializable {
    @Column(name = "ipm_urbana")
    private Double ipmUrbana;
}
