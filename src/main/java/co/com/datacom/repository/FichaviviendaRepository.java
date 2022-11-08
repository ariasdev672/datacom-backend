package co.com.datacom.repository;

import co.com.datacom.entity.FichaVivienda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FichaviviendaRepository extends JpaRepository<FichaVivienda, Long> {
}
