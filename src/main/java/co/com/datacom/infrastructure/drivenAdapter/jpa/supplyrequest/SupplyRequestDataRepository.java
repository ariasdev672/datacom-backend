package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupplyRequestDataRepository extends JpaRepository<SupplyRequestData, String> {

    @Query("SELECT DISTINCT sr FROM SupplyRequestData sr "
            + "LEFT JOIN FETCH sr.proyectos "
            + "WHERE sr.id = :id")
    Optional<SupplyRequestData> findByIdWithProjects(@Param("id") String id);
}
