package co.com.datacom.repository.permissions;

import co.com.datacom.entity.permissions.ModuleAction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuleActionRepository extends JpaRepository<ModuleAction, Long> {

    List<ModuleAction> findAllByModule_IdOrderByDisplayOrderAsc(Long moduleId);

    List<ModuleAction> findAllByIdIn(List<Long> ids);
}
