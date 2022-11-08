package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoIndicador;

import java.util.List;

@Repository
public interface IIcoIndicadorRepository extends JpaRepository<IcoIndicador, Long> {

    List<IcoIndicador> findAllByOrderByTemaAsc();

}
