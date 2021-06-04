package co.com.datacom.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Table(name = "informacion_general")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class InformacionGeneral extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
    
    @ManyToOne
    @JoinColumn(name="id_municipio", nullable=true)
    private Municipio municipio;    
    
    @Column(name = "region")
    private String region;
    @Column(name = "extension")
    private String extension;
    @Column(name = "limite_norte")
    private String limiteNorte;
    @Column(name = "limite_sur")
    private String limiteSur;
    @Column(name = "limite_oriente")
    private String limiteOriente;
    @Column(name = "limite_occiendente")
    private String limiteOccidente;
    @Column(name = "composicion")
    private String composicion;
    @Column(name = "gentilicio")
    private String gentilicio;
    @Column(name = "altitud")
    private String altitud;
    
    @Column(name = "fecha_fundacion")
    private String fechaFundacion;
    
    @Column(name = "categoria")
    private String categoria;
    @Column(name = "emblema")
    private String emblema;
    @Column(name = "personaje_representativo")
    private String personajeRepresentativo;
    @Column(name = "poblacion_urbana")
    private Integer poblacionUrbana;
    @Column(name = "poblacion_rural")
    private Integer poblacionRural;
    @Column(name = "no_hombres")
    private Integer noHombres;
    @Column(name = "no_mujeres")
    private Integer noMujeres;
    @Column(name = "no_indigenas")
    private Integer noIndigenas;
    @Column(name = "no_afro")
    private Integer noAfro;
    @Column(name = "tasa_fecundidad")
    private String tasaFecundidad;
    @Column(name = "tasa_natalidad")
    private String tasaNatalidad;
    @Column(name = "densidad")
    private Integer densidad;
    @Column(name = "alcalde")
    private String alcalde;
    @Column(name = "partido_politico")
    private String partidoPolitico;
    @Column(name = "telefono_alcalde")
    private String telefonoAlcalde;
    @Column(name = "correo_alcalde")
    private String correoAlcalde;
    @Column(name = "direccion_alcaldia")
    private String direccionAlcaldia;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "horario_de_atencion")
    private String horarioDeAtencion;
    @Column(name = "correo")
    private String correo;
    @Column(name = "pagina_de_facebook")
    private String paginaDeFacebook;
    @Column(name = "pagina_web")
    private String paginaWeb;
    @Column(name = "numero_funcionarios")
    private String numeroFuncionarios;
    
    @Column(name = "porcentaje_elecciones", nullable = true, length = 5)
    private String porcentajeElecciones;
    
    @Column(name = "total_votos_alcalde", nullable = true, length = 15)
    private String totalVotosAlcalde;
    
    @Column(name = "porcentaje_votos", nullable = true, length = 5)
    private String porcentajeVotos;
    
    @Column(name = "producto_artesanal", nullable = true, length = 155)
    private String productoArtesanal;
    
    @Column(name = "riquesa_natural", nullable = true, length = 155)
    private String riquesaNatural;
    
    @Column(name = "expresion_cultural", nullable = true, length = 155)
    private String expresionCultural;
    
    @Column(name = "expresion_artistica", nullable = true, length = 155)
    private String expresionArtistica;


}
