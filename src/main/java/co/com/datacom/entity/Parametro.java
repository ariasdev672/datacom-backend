package co.com.datacom.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "parametro")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class Parametro extends Transversal implements Serializable {
    private static final long serialVersionUID = 1L;
    @Column(name="codigo", nullable= true, length=10)
    private String codigo;
    @Column(name="nombre", nullable= false, length=200)
    private String nombre;
    @ManyToOne
    @JoinColumn(name="idCategoria", nullable=false)
    private Categoria categoria;
    @Column(name = "datosAdicionales" ,columnDefinition = "blob" , nullable = true)
    private String datoAdicional;

    @JsonIgnore
    @ManyToMany(mappedBy ="otrasFuentesDeCaptacionDeAgua" )
    private List<FichaVivienda> otrasfuentesDeCapatacionDeAguaFichavivienda;

    @JsonIgnore
    @ManyToMany(mappedBy = "productos")
    private List<FichaVivienda> productoFichaVivienda;
    @JsonIgnore
    @ManyToMany(mappedBy = "riegos")
    private List<FichaVivienda> riegosFichaVivienda;

    @JsonIgnore
    @ManyToMany(mappedBy = "serviciosPublicos")
    private List<FichaVivienda> serviciosFichaVivienda;
    @JsonIgnore
    @ManyToMany( mappedBy = "discapacidadesReportadas")
    private List<Integrante> discapacidadIntegrante;
    @JsonIgnore
    @ManyToMany(mappedBy = "programasReportado")
    private List<Integrante> programasIntegrante;
}
