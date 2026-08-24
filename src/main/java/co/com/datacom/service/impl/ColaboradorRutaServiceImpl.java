package co.com.datacom.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import co.com.datacom.entity.ColaboradorRuta;
import co.com.datacom.repository.IColaboradorRutaRepository;
import co.com.datacom.service.IColaboradorRutaService;

@Service
public class ColaboradorRutaServiceImpl implements IColaboradorRutaService {

    @Autowired
    private IColaboradorRutaRepository repository;

    @Override
    public List<ColaboradorRuta> listarPorColaborador(String colaboradorId) throws Exception {
        return repository.findByColaboradorIdAndEstadoTrue(colaboradorId);
    }

    @Override
    @Transactional
    public void guardar(String colaboradorId, List<String> rutaPaths, List<String> rutaNombres) throws Exception {
        // Soft-delete existing assignments
        List<ColaboradorRuta> existentes = repository.findByColaboradorIdAndEstadoTrue(colaboradorId);
        for (ColaboradorRuta r : existentes) {
            r.setEstado(false);
            repository.save(r);
        }

        // Create new assignments
        if (rutaPaths != null && !rutaPaths.isEmpty()) {
            List<ColaboradorRuta> nuevas = new ArrayList<>();
            for (int i = 0; i < rutaPaths.size(); i++) {
                ColaboradorRuta ruta = ColaboradorRuta.builder()
                    .colaboradorId(colaboradorId)
                    .rutaPath(rutaPaths.get(i))
                    .rutaNombre(rutaNombres != null && i < rutaNombres.size() ? rutaNombres.get(i) : null)
                    .build();
                ruta.prePersist();
                nuevas.add(ruta);
            }
            repository.saveAll(nuevas);
        }
    }
}
