package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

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
    @Column(name = "ano")
    private String ano;
    @Column(name = "ipm_urbana")
    private Double ipmUrbana;
    @Column(name = "ipm_rural")
    private Double ipmRural;
    @Column(name = "ipm_total")
    private Double ipmTotal;
    @Column(name = "nbi_urbano")
    private Double nbi_urbano;
    @Column(name = "nbi_rural")
    private Double nbi_rural;
    @Column(name = "pcm")
    private Double pcm;
    @Column(name = "pcm_urbano")
    private Double pcmUrbano;
    @Column(name = "pcmRural")
    private Double pcmRural;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;


}
