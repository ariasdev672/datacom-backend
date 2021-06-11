package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoTema;

@Repository
public interface IIcoTemaRepository extends JpaRepository<IcoTema, Long> {

}
