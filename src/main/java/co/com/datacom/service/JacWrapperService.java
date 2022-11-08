package co.com.datacom.service;

import co.com.datacom.dto.JacWrapper;
import co.com.datacom.entity.*;

import java.util.List;

public interface JacWrapperService {
    public Long registrar(JacWrapper jacWrapper);
    public void registrarContratos(List<ContratosJac> contratos, Jac jac);
    public void registrarProyectosProductivos(List<ProyectosProductivos> proyectosProductivos,  Jac jac);
    public void registrarJuntaDirectiva(List<JuntaDirectivaJac> juntasDirectivasJac, Jac jac);
    public void registrarParticipaciones(List<ParticipacionJac> participants, Jac jac);
    public void registrarHabilidad(List<HabilidadesJac> habilidadesJac, Jac jac);
}
