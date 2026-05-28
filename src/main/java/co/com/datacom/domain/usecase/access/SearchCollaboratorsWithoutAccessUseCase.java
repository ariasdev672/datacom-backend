package co.com.datacom.domain.usecase.access;

import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Devuelve la lista de colaboradores que aún NO tienen acceso al sistema,
 * opcionalmente filtrada por un término de búsqueda libre (nombre o email).
 *
 * UX: el administrador no debería poder seleccionar un colaborador que ya
 * tiene acceso — esto evita el error 409 más adelante en el flujo.
 */
@RequiredArgsConstructor
public class SearchCollaboratorsWithoutAccessUseCase {

    private final ColaboradorRepository colaboradorRepository;
    private final UserAccessRepository userAccessRepository;

    public List<Colaborador> execute(String term) {
        // 1) Cargar IDs de colaboradores que YA tienen acceso (set en memoria)
        Set<String> withAccessIds = new HashSet<>(getCollaboratorIdsWithAccess());

        // 2) Listar todos los colaboradores y filtrar
        return colaboradorRepository.findAll().stream()
                .filter(c -> !withAccessIds.contains(c.getId()))
                .filter(c -> matchesTerm(c, term))
                .filter(c -> "Activo".equalsIgnoreCase(c.getEstado()) || c.getEstado() == null)
                .limit(50) // límite de seguridad: nunca devolver toda la base de empleados
                .collect(Collectors.toList());
    }

    /**
     * Hook para que el adapter inyecte la lista de IDs.
     * En la implementación real usamos un método extra del gateway.
     */
    private List<String> getCollaboratorIdsWithAccess() {
        // Estrategia: iteramos sobre todos los colaboradores y consultamos.
        // Para volúmenes mayores conviene exponer findAllCollaboratorIdsWithAccess()
        // directamente en el gateway.
        return colaboradorRepository.findAll().stream()
                .map(Colaborador::getId)
                .filter(userAccessRepository::existsByCollaboratorId)
                .collect(Collectors.toList());
    }

    private boolean matchesTerm(Colaborador c, String term) {
        if (term == null || term.isBlank()) return true;
        String needle = term.toLowerCase();
        return contains(c.getNombreCompleto(), needle)
                || contains(c.getCorreoElectronico(), needle)
                || contains(c.getNumeroDocumento(), needle)
                || contains(c.getCargoAsignado(), needle)
                || contains(c.getAreaDepartamento(), needle);
    }

    private boolean contains(String value, String needle) {
        return value != null && value.toLowerCase().contains(needle);
    }
}
