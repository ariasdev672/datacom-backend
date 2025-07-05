package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "reportes_generales")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ReportesGenerales extends Transversal implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name="reporte", nullable= true, length=145)
    private String reporte;

    @Column(name="url", nullable= true, length=145)
    private String url;

    @ManyToOne
    @JoinColumn(name="categoria_reporte_id", nullable=false)
    private CategoriaReporte categoriaReporte;
}
