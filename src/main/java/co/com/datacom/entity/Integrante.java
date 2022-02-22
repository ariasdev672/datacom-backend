package co.com.datacom.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
@Entity
@Table(name = "integrantes_hogar")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class Integrante extends Transversal implements Serializable {
    @Column(name = "no_orden")
    private Integer noOrden;
    @Column(name = "es_jefe_de_hogar")
    private Boolean esJefeDeHogar;
    @OneToOne
    @JoinColumn(name = "id_tipo_documento", referencedColumnName = "id", nullable = false)
    private Parametro tipoDocumento;
    @Column(name = "no_documento")
    private String noDocumento;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @OneToOne
    @JoinColumn(name = "id_nivel_educativo", referencedColumnName = "id", nullable = false)
    private Parametro nivelEducativo;
    @OneToOne
    @JoinColumn(name = "id_etnia", referencedColumnName = "id", nullable = false)
    private Parametro etnia;
    @OneToOne
    @JoinColumn(name = "id_ocupacion", referencedColumnName = "id", nullable = false)
    private Parametro ocupacion;
    @OneToOne
    @JoinColumn(name = "id_seguridad_social", referencedColumnName = "id")
    private Parametro seguridadSocial;
    @OneToOne
    @JoinColumn(name = "id_nivel_ingreso", referencedColumnName = "id")
    private Parametro nivelIngreso;
    @Column(name = "presenta_incapacidad")
    private Boolean presentaIncapacidad;
    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable( name = "integrantes_hogar_discapacidadesReportadas",
            joinColumns = {@JoinColumn(name = "discapacidadIntegrante_id")},
            inverseJoinColumns = {@JoinColumn(name = "discapacidadesReportadas_id")})
    private List<Parametro> discapacidadesReportadas;
    @Column(name = "esta_afiliado_programas_gobierno")
    private Boolean estaAfiliadoProgramasGobierno;
    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable( name = "integrantes_hogar_programasReportado",
            joinColumns = {@JoinColumn(name = "programasIntegrante_id")},
            inverseJoinColumns = {@JoinColumn(name = "programasReportado_id")})
    private List<Parametro> programasReportado;
    @OneToOne
    @JoinColumn(name = "id_parentesco_jefe_de_hogar", referencedColumnName = "id")
    private Parametro parentescoJefeDeHogar;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "id_fichavivienda")
    private FichaVivienda hogar;
}
