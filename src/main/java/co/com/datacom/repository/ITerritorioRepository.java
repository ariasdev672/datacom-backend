package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Territorio;

@Repository
public interface ITerritorioRepository extends JpaRepository<Territorio, Long>{

}
