package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;


@Entity
@Table(name = "instituciones_educativas")
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
public class InstitucionesEducativas extends Transversal {

    @Column(name = "tipo_institucion")
    private String tipoInstitucion;
    
    @OneToOne
    @JoinColumn(name = "id_nivel", referencedColumnName = "id", nullable = false)
    private Parametro nivel;
    
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "email")
    private String email;
    @Column(name = "no_profesores")
    private Integer noProfesores;
    @Column(name = "no_alumnos")
    private Integer noAlumnos;
    @Column(name = "no_aulas")
    private Integer noAulas;
    @Column(name = "restaurante_escolar",  columnDefinition = "TINYINT(1)")
    private Boolean restauranteEscolar;
    @Column(name = "unidad_sanitaria",  columnDefinition = "TINYINT(1)")
    private Boolean unidadSanitaria;
    @Column(name = "biblioteca",  columnDefinition = "TINYINT(1)")
    private Boolean biblioteca;
    @Column(name = "auditorio",  columnDefinition = "TINYINT(1)")
    private Boolean auditorio;
    
    @Column(name = "servicio_energia",  columnDefinition = "TINYINT(1)")
    private Boolean servicioEnergia;
    
    @Column(name = "servicio_acueducto",  columnDefinition = "TINYINT(1)")
    private Boolean servicioAcueducto;
    
    @Column(name = "estado_planta_fisica")
    private String estadoPlantaFisica;
    @Column(name = "area_construida")
    private Double areaConstruida;
    @Column(name = "areaTotal")
    private Double areaTotal;
    
    @OneToOne
    @JoinColumn(name = "id_disposicion_excreta", referencedColumnName = "id", nullable = false)
    private Parametro disposicionExcreta;
    
    @OneToMany(mappedBy = "intitucionesEducativas")
    private List<PersonalInstitucionEducativa> personalInstitucionEducativa;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "id_encuesta", referencedColumnName = "id")
    private Encuesta encuesta;


}
