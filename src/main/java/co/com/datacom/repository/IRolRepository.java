package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Rol;

@Repository
public interface IRolRepository extends JpaRepository<Rol, Long> {

}
