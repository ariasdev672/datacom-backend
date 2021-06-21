package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Integrante;

@Repository
public interface IIntegranteRepository extends JpaRepository<Integrante, Long> {

}
