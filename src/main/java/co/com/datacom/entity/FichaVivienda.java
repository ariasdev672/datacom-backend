package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "ficha_vivienda")
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class FichaVivienda  extends Transversal{
    private String codigo;
    private Long id;
 /*   private Municipio municipio;
    private Area area;
    private LocalDate fechaRegistro;
    private MaterialPredominanteParedes materialPredominanteParedes;
    private Integer estadoParedes;
    private MaterialPredominantePisos materialPredominantePisos;
    private Integer estadoPisos;
    private MaterialPredominanteTecho materialPredominanteTecho;
    private Integer estadoTechos;
    private List<ServicioPublico> serviciosPublicos;
    private Integer calidadDelAgua;
    private Integer frecuenciaServicioAcueducto;
    private List<FuentesDeCaptacionDeAgua> otrasFuentesDeCaptacionDeAgua;
    private Integer noHogares;*/

}
