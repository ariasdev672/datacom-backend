package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;


@Entity
@Table(name = "municipio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString
public class Municipio  extends Transversal implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name="codigoDane", nullable= false, length=20)
    private String codigoDane;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name="codigoSucursal", nullable= true, length=20)
    private String codigoSucursal;
    
    @Column(name="nombreMunicipio", nullable= false, length=20)
    private String nombreMunicipio;
    
    @ManyToOne
    @JoinColumn(name="departamento_id", nullable=false)
    private Departamento departamento;
    
//    @OneToOne(mappedBy = "municipio")
//    private InformacionGeneral informacionGeneral;
    
//    @OneToMany(mappedBy = "municipioPoblacion")
//    private List<PoblacionPorRangoDeEdad> poblacionPorRangoDeEdads;
    
    
//    @OneToMany(mappedBy = "municipio")
//    private List<CalidadDeVida> calidadVida;
    
//    @OneToMany(mappedBy = "municipioCoberturaServicio")
//    private List<CoberturaEnServicios> coberturaEnServicios;
    
//    @OneToMany(mappedBy = "municipioEducacion")
//    private List<Educacion> listaEducacion;
    
//    @OneToMany(mappedBy = "municipioVivienda")
//    private List<Vivienda> listaVivienda;
    
//    @OneToMany(mappedBy = "municipioSeguridad")
//    private List<Seguridad> listaSeguridad;
    
//    @OneToMany(mappedBy = "administracionPublicaMunicipio")
//    private List<AdministracionPublica> administracionPublica;

}
