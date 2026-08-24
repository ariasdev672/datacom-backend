package co.com.datacom.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.com.datacom.entity.ColaboradorRuta;

@Repository
public interface IColaboradorRutaRepository extends JpaRepository<ColaboradorRuta, Long> {
    List<ColaboradorRuta> findByColaboradorIdAndEstadoTrue(String colaboradorId);
    void deleteByColaboradorIdAndEstadoTrue(String colaboradorId);
}
