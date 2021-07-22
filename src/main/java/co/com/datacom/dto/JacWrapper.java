package co.com.datacom.dto;

import co.com.datacom.entity.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class JacWrapper implements Serializable {
    private static final long serialVersionUID = 1L;
    private Jac jac;
    private List<JuntaDirectivaJac> juntaDirectivaJac;
    private List<ContratosJac> contratos;
    private List<ProyectosProductivos> proyectosProductivos;
    private List<ParticipacionJac> ParticipacionesJac;
    private List<HabilidadesJac> habilidadesJac;

}
