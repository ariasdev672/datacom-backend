package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "economia_propia_marca")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class EconomiaPropiaMarca extends Transversal implements Serializable {

    @Column(name = "principales_productos")
    private String principalesProducto;
    @Column(name = "producto_artesanal_caracteristico")
    private String productoArtesanalCaracteristico;
    @Column(name = "riqueza_natural")
    private String riquezaNatural;
    @Column(name = "bien_o_expresion_municipal")
    private String bienOExpresionMunicipal;
    @Column(name = "expresion_artistica")
    private String expresionArtistica;
}
