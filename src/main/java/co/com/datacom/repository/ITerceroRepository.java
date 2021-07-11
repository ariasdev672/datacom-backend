package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Tercero;

@Repository
public interface ITerceroRepository extends JpaRepository<Tercero, Long> {

}
