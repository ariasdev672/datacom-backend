package co.com.datacom.domain.usecase.access;

import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import lombok.RequiredArgsConstructor;

import java.text.Normalizer;
import java.util.Optional;

/**
 * Sugiere un username para el Paso 2 del wizard.
 *
 * Algoritmo:
 *  1. Tomar el nombre completo → quitar tildes y caracteres especiales (Normalizer.NFD).
 *  2. Construir candidato primario: primernombre.apellido (todo en minúsculas).
 *  3. Si está tomado: alternativa con inicial → n.apellido.
 *
 * UX (Recognition over Recall): el admin recibe una sugerencia razonable
 * y solo confirma — no tiene que inventar un username.
 */
@RequiredArgsConstructor
public class SuggestUsernameUseCase {

    private final ColaboradorRepository colaboradorRepository;
    private final UserAccessRepository userAccessRepository;

    public Result execute(String collaboratorId) {
        Colaborador c = colaboradorRepository.findAll().stream()
                .filter(x -> collaboratorId.equals(x.getId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Colaborador no encontrado: " + collaboratorId));

        String[] parts = normalize(c.getNombreCompleto());
        String firstName = parts.length > 0 ? parts[0] : "user";
        String lastName  = parts.length > 1 ? parts[parts.length - 1] : "x";

        String primary = (firstName + "." + lastName).toLowerCase();
        String alternative = (firstName.charAt(0) + "." + lastName).toLowerCase();

        boolean available = !userAccessRepository.existsByUsername(primary);
        return new Result(primary, alternative, available);
    }

    private String[] normalize(String fullName) {
        if (fullName == null || fullName.isBlank()) return new String[0];
        String clean = Normalizer.normalize(fullName, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .replaceAll("[^A-Za-z\\s]", "")
                .trim()
                .replaceAll("\\s+", " ");
        return clean.split(" ");
    }

    public record Result(String primary, String alternative, boolean available) {}

    public Optional<Colaborador> findById(String id) {
        return colaboradorRepository.findAll().stream()
                .filter(c -> id.equals(c.getId()))
                .findFirst();
    }
}
