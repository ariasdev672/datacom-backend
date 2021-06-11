package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Jac;

@Repository
public interface IJacRepository extends JpaRepository<Jac, Long> {

}
