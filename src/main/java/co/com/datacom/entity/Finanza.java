package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "finanza_municipales")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Finanza extends Transversal implements Serializable {
    @OneToOne
    private Parametro idFinanza;
    @Column(name = "ano")
    private String ano;
    @Column(name = "valor")
    private Double valor;


}
