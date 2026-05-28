package co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano;

import co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano.data.ColaboradorData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAColaboradorRepository extends JpaRepository<ColaboradorData, String> {
}
