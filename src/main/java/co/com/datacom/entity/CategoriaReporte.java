package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "categoria_reportes")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class CategoriaReporte extends Transversal implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name="icono", nullable= true, length=35)
    private String icono;

    @Column(name="categoria", nullable= true, length=45)
    private String categoria;
}
