package co.com.datacom.entity;

import javax.persistence.*;
import java.io.Serializable;

@Table(name = "politica_publica")
@Entity
public class PoliticasPublicas extends Transversal implements Serializable {

    @OneToOne
    @JoinColumn(name = "id_municipio", referencedColumnName = "id", nullable = false)
    private Parametro tipoPolitica;
    @Column(name = "numero")
    private String numero;
    @Column(name = "ano")
    private String ano;

}
