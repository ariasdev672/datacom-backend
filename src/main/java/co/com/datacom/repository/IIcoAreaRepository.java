package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoArea;

@Repository
public interface IIcoAreaRepository extends JpaRepository<IcoArea, Long> {

}
