package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoEvaluacion;

@Repository
public interface IIcoEvaluacionRepository extends JpaRepository<IcoEvaluacion, Long> {

}
