package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

/*@Entity
@Table(name = "cobertura_en_servicios")*/
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class CoberturaEnServicios extends  Transversal implements Serializable {
    @Column(name = "energia_electrica")
    private Double energiaElectrica;
}
