package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "administracion_publica")
public class AdministracionPublica extends Transversal implements Serializable {

    @OneToOne
    @JoinColumn(name = "id_gabinete", referencedColumnName = "id", nullable = false)
    private Parametro idGabinete;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "correo")
    private String correo;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "id_municipio_administracion")
    private Municipio administracionPublicaMunicipio;
}
