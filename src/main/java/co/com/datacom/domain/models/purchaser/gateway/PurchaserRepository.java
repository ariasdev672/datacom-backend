package co.com.datacom.domain.models.purchaser.gateway;

import co.com.datacom.domain.models.purchaser.Purchaser;

import java.util.List;
import java.util.Optional;

public interface PurchaserRepository {
    Purchaser save(Purchaser purchaser);
    Optional<Purchaser> findById(String id);
    List<Purchaser> findAll();
    void deleteById(String id);
}
