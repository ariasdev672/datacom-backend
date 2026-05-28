package co.com.datacom.repository.permissions;

import co.com.datacom.entity.permissions.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {

    List<Module> findAllByActiveTrueOrderByDisplayOrderAsc();
}
