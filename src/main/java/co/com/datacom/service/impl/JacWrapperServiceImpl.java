package co.com.datacom.service.impl;

import co.com.datacom.dto.JacWrapper;
import co.com.datacom.entity.*;
import co.com.datacom.repository.*;
import co.com.datacom.service.JacWrapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JacWrapperServiceImpl implements JacWrapperService {

    @Autowired
   private IJacRepository jacRepository;

    @Autowired
    private JuntaDirectivaJacRepository juntaDirectivaJacRepository;

    @Autowired
    private ContratosJacRepository contratosJacRepository;

    @Autowired
    private ProyectosProductivosRepository proyectosProductivosRepository;

    @Autowired
    private ParticipacionJacRepository participacionJacRepository;

    @Autowired HabilidadesJacRepository habilidadesJacRepository;

    @Override
    public Long registrar(JacWrapper jacWrapper) {
    Jac jac = jacWrapper.getJac();
    Jac jacSave =jacRepository.save(jac);

    registrarContratos(jacWrapper.getContratos(), jacSave);
    registrarHabilidad(jacWrapper.getHabilidadesJac(),jacSave);
    registrarParticipaciones(jacWrapper.getParticipacionesJac(),jacSave);
    registrarJuntaDirectiva(jacWrapper.getJuntaDirectivaJac(),jacSave);
    registrarProyectosProductivos(jacWrapper.getProyectosProductivos(),jacSave);
        return jacSave.getId();
    }

    @Override
    public void registrarContratos(List<ContratosJac> contratos, Jac jac) {
        contratos.stream().forEach(c->c.setJac(jac));
        contratosJacRepository.saveAll(contratos);
    }

    @Override
    public void registrarProyectosProductivos(List<ProyectosProductivos> proyectosProductivos, Jac jac) {
    proyectosProductivos.stream().forEach(p->p.setJac(jac));
    proyectosProductivosRepository.saveAll(proyectosProductivos);

    }

    @Override
    public void registrarJuntaDirectiva(List<JuntaDirectivaJac> juntasDirectivasJac, Jac jac) {
    juntasDirectivasJac.stream().forEach(j->j.setJac(jac));
    juntaDirectivaJacRepository.saveAll(juntasDirectivasJac);
    }

    @Override
    public void registrarParticipaciones(List<ParticipacionJac> participants, Jac jac) {
        participants.stream().forEach(p->p.setJac(jac));
        participacionJacRepository.saveAll(participants);
    }

    @Override
    public void registrarHabilidad(List<HabilidadesJac> habilidadesJac, Jac jac) {
        habilidadesJac.stream().forEach(h->h.setJac(jac));
        habilidadesJacRepository.saveAll(habilidadesJac);
    }
}
