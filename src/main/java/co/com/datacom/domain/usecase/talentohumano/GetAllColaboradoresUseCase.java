package co.com.datacom.domain.usecase.talentohumano;

import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetAllColaboradoresUseCase {
    private final ColaboradorRepository repository;

    public List<Colaborador> execute() {
        return repository.findAll();
    }
}
