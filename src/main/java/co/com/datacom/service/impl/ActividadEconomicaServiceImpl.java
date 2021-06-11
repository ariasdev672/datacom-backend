package co.com.datacom.service.impl;

import co.com.datacom.entity.ActividadEconomica;
import co.com.datacom.repository.ActividadesEconomicasRepository;
import co.com.datacom.service.ActividadEconomicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ActividadEconomicaServiceImpl implements ActividadEconomicaService {

    @Autowired
    private ActividadesEconomicasRepository actividadesEconomicasRepository;
    @Override
    public Long guardar(ActividadEconomica actividadEconomica) throws Exception {
        return actividadesEconomicasRepository.save(actividadEconomica).getId();
    }

    @Override
    public List<ActividadEconomica> listar() throws Exception {
        return actividadesEconomicasRepository.findAll();
    }

    @Override
    public Optional<ActividadEconomica> listarPorId(Long id) throws Exception {
        return actividadesEconomicasRepository.findById(id);
    }

    @Override
    public List<ActividadEconomica> listarPorEncuesta(Long id) throws Exception {
        return actividadesEconomicasRepository.findByEncuesta_Id(id);
    }
}
