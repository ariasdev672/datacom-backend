package co.com.datacom.permisson;


import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

/**
 * PASO 5c — El ADAPTADOR propiamente dicho.
 * -----------------------------------------------------------------
 * Esta es la clase que conecta el mundo del dominio (PermisoRuta,
 * puerto PermisoRutaRepositoryPort) con el mundo de Hibernate
 * (PermisoRutaEntity, PermisoRutaJpaRepository).
 *
 * Su trabajo es traducir: recibe un PermisoRuta (dominio) y lo
 * convierte a PermisoRutaEntity (Hibernate) para guardarlo, y al
 * revés cuando lee.
 *
 * Si el usuario ya tenía un registro para esa ruta, se ACTUALIZA
 * (no se duplica) — por eso primero se busca con
 * findByIdUsuarioAndNombreRuta antes de guardar.
 */

@Component
public class PermisoRutaRepositoryAdapter implements PermisoRutaRepositoryPort {
    private final PermisoRutaJpaRepository permisoRutaJpaRepository;

    public PermisoRutaRepositoryAdapter(PermisoRutaJpaRepository permisoRutaJpaRepository) {
        this.permisoRutaJpaRepository = permisoRutaJpaRepository;
    }

    @Override
    public void save(PermisoRuta permisoRuta) {

        PermisoRutaEntity permisoRutaEntity = new PermisoRutaEntity(permisoRuta.getIdUsuario(), permisoRuta.getRuta(),
                permisoRuta.isEnabled());
        
        Optional<PermisoRutaEntity> optionalPermisoRutaEntity = permisoRutaJpaRepository.findByIdUsuarioAndRuta(permisoRuta.getIdUsuario(), permisoRuta.getRuta());
        if (optionalPermisoRutaEntity.isPresent()) {
            permisoRutaEntity.setId(optionalPermisoRutaEntity.get().getId());
            permisoRutaEntity.setEnabled(permisoRuta.isEnabled());
        }
        permisoRutaJpaRepository.save(permisoRutaEntity);
    }

    @Override
    public List<PermisoRuta> findByUsuario(UUID idUsuario) {
        return permisoRutaJpaRepository.findByIdUsuario(idUsuario).stream()
        .map(entity -> new PermisoRuta(entity.getId(),entity.getRuta(), entity.isEnabled()))
        .collect(Collectors.toList());
    }
}
