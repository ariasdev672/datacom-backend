package co.com.datacom.service.impl;

import co.com.datacom.entity.Balance;
import co.com.datacom.repository.BalanceRepository;
import co.com.datacom.service.BalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BalanceServiceImpl implements BalanceService {

    @Autowired
    private BalanceRepository balanceRepository;

    @Override
    public Long guardar(Balance balance) throws Exception {
        return balanceRepository.save(balance).getId();
    }

    @Override
    public List<Balance> listar() throws Exception {
        return balanceRepository.findAll();
    }

    @Override
    public Optional<Balance> listarPorId(Long id) throws Exception {
        return balanceRepository.findById(id);
    }
}
