package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoIndicador;

@Repository
public interface IIcoIndicadorRepository extends JpaRepository<IcoIndicador, Long> {

}
