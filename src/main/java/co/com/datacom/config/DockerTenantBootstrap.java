package co.com.datacom.config;

import co.com.datacom.config.multitenant.TenantContext;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("docker")
public class DockerTenantBootstrap {

    @Value("${datacom.defaultTenant}")
    private String defaultTenant;

    @PostConstruct
    void init() {
        TenantContext.setCurrentTenant(defaultTenant);
    }
}
