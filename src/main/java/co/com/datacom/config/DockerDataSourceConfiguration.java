package co.com.datacom.config;

import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

/**
 * En Docker usa un único DataSource (spring.datasource.* del compose),
 * sin routing multitenant que falla al arrancar JPA.
 */
@Configuration
@ConditionalOnProperty(name = "datacom.multitenant.enabled", havingValue = "false")
@EnableConfigurationProperties(DataSourceProperties.class)
public class DockerDataSourceConfiguration {

    @Bean
    @Primary
    public DataSource dataSource(DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder().build();
    }
}
