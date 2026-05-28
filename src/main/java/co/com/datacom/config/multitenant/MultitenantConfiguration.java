package co.com.datacom.config.multitenant;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

@Slf4j
@Configuration
@ConditionalOnProperty(name = "datacom.multitenant.enabled", havingValue = "true", matchIfMissing = true)
public class MultitenantConfiguration {

    @Value("${datacom.defaultTenant}")
    private String defaultTenant;

    @Value("${datacom.tenants.location:allTenants}")
    private String tenantsLocation;

    @Bean
    public DataSource dataSource(Environment environment) throws IOException {
        Map<Object, Object> resolvedDataSources = new HashMap<>();

        if (tenantsLocation.startsWith("classpath:")) {
            loadFromClasspath(tenantsLocation.substring("classpath:".length()), resolvedDataSources);
        } else {
            loadFromFilesystem(Paths.get(tenantsLocation).toFile(), resolvedDataSources);
            if (resolvedDataSources.isEmpty()) {
                log.warn("Sin tenants en '{}', usando classpath:tenants-docker", tenantsLocation);
                loadFromClasspath("tenants-docker", resolvedDataSources);
            }
        }

        if (resolvedDataSources.isEmpty()) {
            throw new IllegalStateException(
                    "No hay datasources de tenant. Perfil activo: "
                            + Arrays.toString(environment.getActiveProfiles())
                            + ". En Docker use SPRING_PROFILES_ACTIVE=docker");
        }

        if (!resolvedDataSources.containsKey(defaultTenant)) {
            throw new IllegalStateException(
                    "datacom.defaultTenant='" + defaultTenant + "' no existe. Disponibles: "
                            + resolvedDataSources.keySet());
        }

        log.info("Tenants cargados: {}", resolvedDataSources.keySet());
        log.info("Tenant por defecto: {}", defaultTenant);

        DataSource defaultDs = (DataSource) resolvedDataSources.get(defaultTenant);
        MultitenantDataSource dataSource = new MultitenantDataSource();
        dataSource.setDefaultTenant(defaultTenant);
        dataSource.setFallbackDataSource(defaultDs);
        dataSource.setDefaultTargetDataSource(defaultDs);
        dataSource.setTargetDataSources(resolvedDataSources);
        dataSource.afterPropertiesSet();

        TenantContext.setCurrentTenant(defaultTenant);
        return dataSource;
    }

    private void loadFromFilesystem(File tenantsDir, Map<Object, Object> resolved) throws IOException {
        if (!tenantsDir.exists() || !tenantsDir.isDirectory()) {
            log.warn("Directorio de tenants inexistente o invalido: {}", tenantsDir.getAbsolutePath());
            return;
        }
        File[] files = tenantsDir.listFiles();
        if (files == null || files.length == 0) {
            return;
        }
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".properties")) {
                loadProperties(file.getName(), new FileInputStream(file), resolved);
            }
        }
    }

    private void loadFromClasspath(String location, Map<Object, Object> resolved) throws IOException {
        String pattern = "classpath:" + location + "/*.properties";
        Resource[] resources = new PathMatchingResourcePatternResolver().getResources(pattern);
        if (resources == null || resources.length == 0) {
            log.warn("No se encontraron recursos en {}", pattern);
            return;
        }
        for (Resource resource : resources) {
            try (InputStream in = resource.getInputStream()) {
                loadProperties(resource.getFilename(), in, resolved);
            }
        }
    }

    private void loadProperties(String sourceName, InputStream in, Map<Object, Object> resolved)
            throws IOException {
        Properties tenantProperties = new Properties();
        tenantProperties.load(in);
        String tenantId = tenantProperties.getProperty("name");
        if (tenantId == null || tenantId.isBlank()) {
            log.warn("Archivo {} sin propiedad 'name', se omite", sourceName);
            return;
        }
        DataSourceBuilder<?> builder = DataSourceBuilder.create();
        builder.driverClassName(tenantProperties.getProperty("datasource.driver-class-name"));
        builder.username(tenantProperties.getProperty("datasource.username"));
        builder.password(tenantProperties.getProperty("datasource.password"));
        builder.url(tenantProperties.getProperty("datasource.url"));
        resolved.put(tenantId, builder.build());
        log.info("Datasource registrado para tenant '{}' desde {}", tenantId, sourceName);
    }
}
