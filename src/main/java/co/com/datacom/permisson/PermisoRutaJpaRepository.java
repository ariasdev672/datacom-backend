package co.com.datacom.permisson;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;


/**
 * PASO 5b — Repositorio de Spring Data JPA.
 * -----------------------------------------------------------------
 * Extendiendo JpaRepository, Spring genera automáticamente el CRUD
 * básico (save, findById, delete...) y además, con solo escribir el
 * nombre del método siguiendo su convención, genera la consulta SQL
 * por nosotros (no hay que escribir ni una línea de SQL aquí).
 */


public interface PermisoRutaJpaRepository extends JpaRepository<PermisoRutaEntity, UUID> {
    List<PermisoRutaEntity> findByIdUsuario(UUID idUsuario);
    

    Optional<PermisoRutaEntity> findByIdUsuarioAndRuta(UUID idUsuario, String ruta);
}
