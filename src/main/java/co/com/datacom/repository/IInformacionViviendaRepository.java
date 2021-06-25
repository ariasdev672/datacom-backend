package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.InformacionVivienda;

@Repository
public interface IInformacionViviendaRepository extends JpaRepository<InformacionVivienda, Long> {

}
