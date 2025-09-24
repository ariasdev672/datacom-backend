package co.com.datacom.infrastructure.drivenAdapter.jpa.supplier;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.data.SupplierData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SupplierDataRepository extends JpaRepository<SupplierData, String> {
    Optional<SupplierData> findByNit(String nit);

    @Query("SELECT s FROM SupplierData s WHERE (:name IS NULL OR LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND (:nit IS NULL OR LOWER(s.nit) LIKE LOWER(CONCAT('%', :nit, '%')))")
    Page<SupplierData> search(@Param("name") String name, @Param("nit") String nit, Pageable pageable);
}
