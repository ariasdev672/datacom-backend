package co.com.datacom.infrastructure.drivenAdapter.jpa.audit;

import co.com.datacom.infrastructure.drivenAdapter.jpa.audit.data.AuditLogData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogDataRepository extends JpaRepository<AuditLogData, String> {
    List<AuditLogData> findByEntityTypeAndEntityIdOrderByOccurredAtAsc(String entityType, String entityId);
}

