package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoSubarea;

@Repository
public interface IIcoSubareaRepository extends JpaRepository<IcoSubarea, Long> {

}
