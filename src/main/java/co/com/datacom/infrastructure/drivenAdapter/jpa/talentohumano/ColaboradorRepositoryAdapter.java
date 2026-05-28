package co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano;

import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano.data.ColaboradorData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ColaboradorRepositoryAdapter implements ColaboradorRepository {

    private final JPAColaboradorRepository repository;

    @Override
    public Colaborador save(Colaborador colaborador) {
        ColaboradorData data = toData(colaborador);
        if (data.getId() == null || data.getId().isEmpty()) {
            data.setId(UUID.randomUUID().toString());
        }
        ColaboradorData saved = repository.save(data);
        return toDomain(saved);
    }

    @Override
    public List<Colaborador> findAll() {
        return repository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    private ColaboradorData toData(Colaborador domain) {
        return ColaboradorData.builder()
                .id(domain.getId())
                .nombreCargo(domain.getNombreCargo())
                .codigoCargo(domain.getCodigoCargo())
                .areaDepartamento(domain.getAreaDepartamento())
                .nivelJerarquico(domain.getNivelJerarquico())
                .nombreCompleto(domain.getNombreCompleto())
                .tipoDocumento(domain.getTipoDocumento())
                .numeroDocumento(domain.getNumeroDocumento())
                .fechaNacimiento(domain.getFechaNacimiento())
                .genero(domain.getGenero())
                .nacionalidad(domain.getNacionalidad())
                .telefono(domain.getTelefono())
                .correoElectronico(domain.getCorreoElectronico())
                .direccionResidencia(domain.getDireccionResidencia())
                .idPuestoTrabajo(domain.getIdPuestoTrabajo())
                .cargoAsignado(domain.getCargoAsignado())
                .fechaIngreso(domain.getFechaIngreso())
                .tipoContrato(domain.getTipoContrato())
                .salario(domain.getSalario())
                .estado(domain.getEstado())
                .nivelEducativo(domain.getNivelEducativo())
                .profesion(domain.getProfesion())
                .experienciaLaboral(domain.getExperienciaLaboral())
                .urlCertificadoPdf(domain.getUrlCertificadoPdf())
                .eps(domain.getEps())
                .fondoPension(domain.getFondoPension())
                .arl(domain.getArl())
                .createdAt(domain.getCreatedAt() != null ? domain.getCreatedAt().getTime().toString() : null)
                .build();
    }

    private Colaborador toDomain(ColaboradorData data) {
        return Colaborador.builder()
                .id(data.getId())
                .nombreCargo(data.getNombreCargo())
                .codigoCargo(data.getCodigoCargo())
                .areaDepartamento(data.getAreaDepartamento())
                .nivelJerarquico(data.getNivelJerarquico())
                .nombreCompleto(data.getNombreCompleto())
                .tipoDocumento(data.getTipoDocumento())
                .numeroDocumento(data.getNumeroDocumento())
                .fechaNacimiento(data.getFechaNacimiento())
                .genero(data.getGenero())
                .nacionalidad(data.getNacionalidad())
                .telefono(data.getTelefono())
                .correoElectronico(data.getCorreoElectronico())
                .direccionResidencia(data.getDireccionResidencia())
                .idPuestoTrabajo(data.getIdPuestoTrabajo())
                .cargoAsignado(data.getCargoAsignado())
                .fechaIngreso(data.getFechaIngreso())
                .tipoContrato(data.getTipoContrato())
                .salario(data.getSalario())
                .estado(data.getEstado())
                .nivelEducativo(data.getNivelEducativo())
                .profesion(data.getProfesion())
                .experienciaLaboral(data.getExperienciaLaboral())
                .urlCertificadoPdf(data.getUrlCertificadoPdf())
                .eps(data.getEps())
                .fondoPension(data.getFondoPension())
                .arl(data.getArl())
                .build();
    }
}
