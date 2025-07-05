package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "organizaciones")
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
    
    @Column(name = "tipo_actividad", columnDefinition = "LONGTEXT default ''")
    private String tipoActividad;
    
    @Column(name = "contacto")
    private String contacto;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "correo")
    private String correo;
    @Column(name = "direccion")
    private String direccion;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "encuesta_id")
    private Encuesta encuesta;
}
