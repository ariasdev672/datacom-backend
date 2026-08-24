package co.com.datacom.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.validation.annotation.Validated;

@Entity
@Table(name = "colaborador_rutas")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@Validated
public class ColaboradorRuta extends Transversal implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "El colaboradorId es obligatorio")
    @Column(name = "colaborador_id", nullable = false, length = 100)
    private String colaboradorId;

    @NotBlank(message = "El ruta_path es obligatorio")
    @Column(name = "ruta_path", nullable = false, length = 255)
    private String rutaPath;

    @Column(name = "ruta_nombre", length = 255)
    private String rutaNombre;
}
