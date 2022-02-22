package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;

import java.time.LocalDate;
import java.util.List;
@Entity
@Table(name = "ficha_vivienda")
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class FichaVivienda  extends Transversal{
    @Column(name = "codigo")
    private String codigo;
    @OneToOne
    @JoinColumn(name = "id_municipio", referencedColumnName = "id", nullable = false)
    private Municipio municipio;
    @OneToOne
    @JoinColumn(name = "id", referencedColumnName = "id", nullable = false)
    private Parametro area;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "no_habitaciones")
    private Integer noHabitaciones;
    @Column(name = "material_predominate_paredes")
    private String materialPredominanteParedes;
    @Column(name = "estado_paredes")
    private Integer estadoParedes;
    @Column(name = "material_predominante_pisos")
    private String materialPredominantePisos;
    @Column(name = "estado_piso")
    private Integer estadoPisos;
    @Column(name = "material_predominante_techo")
    private String materialPredominanteTecho;
    @Column(name = "estado_techos")
    private Integer estadoTechos;
    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable( name = "ficha_vivienda_serviciosPublicos",
            joinColumns = {@JoinColumn(name = "serviciosFichaVivienda_id")},
            inverseJoinColumns = {@JoinColumn(name = "serviciosPublicos_id")})
    private List<Parametro> serviciosPublicos;
    @Column(name = "calidad_de_agua")
    private Integer calidadDelAgua;
    @Column(name = "frecuencia_servicio_acueducto")
    private Integer frecuenciaServicioAcueducto;
    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable( name = "ficha_vivienda_otrasFuentesDeCaptacionDeAgua",
            joinColumns = {@JoinColumn(name = "otrasfuentesDeCapatacionDeAguaFichavivienda_id")},
            inverseJoinColumns = {@JoinColumn(name = "otrasFuentesDeCaptacionDeAgua_id")})
    private List<Parametro> otrasFuentesDeCaptacionDeAgua;
    @OneToOne
    @JoinColumn(name = "id", referencedColumnName = "id", nullable = false)
    private Parametro formaTenecia;
    @Column(name = "no_integrantes_del_hogar")
    private Integer noIntegrantesDelHogar;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "hogar", orphanRemoval = true)
    private List<Integrante> integrantes;
    @OneToOne
    @JoinColumn(name = "id", referencedColumnName = "id", nullable = false)
    private Parametro manejoExcresiones;
    @OneToOne
    @JoinColumn(name = "id", referencedColumnName = "id", nullable = false)
    private Parametro disposicionDeResiduos;
    @ManyToMany(cascade = CascadeType.MERGE )
    @JoinTable( name = "ficha_vivienda_productos",
            joinColumns = {@JoinColumn(name = "productoFichaVivienda_id")},
            inverseJoinColumns = {@JoinColumn(name = "productos_id")})
    private List<Parametro> productos;
    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable( name = "ficha_vivienda_riegos",
            joinColumns = {@JoinColumn(name = "riegosFichaVivienda_id")},
            inverseJoinColumns = {@JoinColumn(name = "riegos_id")})
    private List<Parametro> riegos;
    @Column(name = "persona_brinda_informacion")
    private String personaBrindaInformacion;
    @Column(name = "no_documento")
    private Integer noDocumento;
    @OneToOne
    @JoinColumn(name = "id_municipio_expedicion_documento", referencedColumnName = "id")
    private Municipio municipioExpedicionDocumento;
    @Column(name = "direccion")
    private String direccion;
    @OneToOne
    @JoinColumn(name = "id_municipio_residencia", referencedColumnName = "id")
    private Municipio municipioDeResidencia;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "email")
    private String email;
    @Column(name = "telefono_persona_contacto")
    private String telefonoPersonaContacto;
    @Column(name = "firma")
    private String firma;
    @OneToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id", nullable = false)
    private Usuario usuario;
}
