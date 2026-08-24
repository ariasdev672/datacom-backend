package co.com.datacom.service;

import java.util.List;
import co.com.datacom.entity.ColaboradorRuta;

public interface IColaboradorRutaService {
    List<ColaboradorRuta> listarPorColaborador(String colaboradorId) throws Exception;
    void guardar(String colaboradorId, List<String> rutaPaths, List<String> rutaNombres) throws Exception;
}
