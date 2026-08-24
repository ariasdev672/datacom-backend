package co.com.datacom.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;

/**
 * Aplica en cada tenant el cambio de esquema al eliminar tipos de presupuesto.
 * Hibernate ddl-auto=update no elimina columnas; Flyway no está habilitado en el proyecto.
 */
@Component
@Order(Integer.MIN_VALUE)
@Slf4j
public class BudgetSchemaMigration implements ApplicationRunner {

    private final DataSource dataSource;

    public BudgetSchemaMigration(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!(dataSource instanceof AbstractRoutingDataSource routingDataSource)) {
            applyMigration("default", dataSource);
            return;
        }

        Map<Object, DataSource> tenants = routingDataSource.getResolvedDataSources();
        if (tenants == null || tenants.isEmpty()) {
            applyMigration("default", routingDataSource);
            return;
        }

        tenants.forEach((tenantId, tenantDataSource) ->
                applyMigration(String.valueOf(tenantId), tenantDataSource));
    }


    private void applyMigration(String tenantId, DataSource tenantDataSource) {
        try (Connection connection = tenantDataSource.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute("ALTER TABLE budgets DROP COLUMN IF EXISTS budget_type_id");
            statement.execute("DROP TABLE IF EXISTS budget_types");
            statement.execute("""
                CREATE TABLE IF NOT EXISTS budget_details (
                    id VARCHAR(36) NOT NULL PRIMARY KEY,
                    budget_id VARCHAR(36) NOT NULL,
                    area_name VARCHAR(200) NOT NULL,
                    description TEXT NOT NULL,
                    quantity INT NOT NULL DEFAULT 1,
                    spent_amount DECIMAL(19, 2) NOT NULL,
                    order_total DECIMAL(19, 2) NOT NULL,
                    detail_date DATE NOT NULL,
                    created_at DATETIME NULL,
                    updated_at DATETIME NULL,
                    CONSTRAINT fk_budget_details_budget FOREIGN KEY (budget_id) REFERENCES budgets (id) ON DELETE CASCADE
                )
                """);
            statement.execute("CREATE INDEX IF NOT EXISTS idx_budget_details_budget_id ON budget_details (budget_id)");
            statement.execute("ALTER TABLE budget_details ADD COLUMN IF NOT EXISTS quantity INT NOT NULL DEFAULT 1");
            log.info("Migración de presupuestos aplicada para tenant '{}'", tenantId);
        } catch (SQLException ex) {
            log.warn(
                    "No se pudo aplicar migración de presupuestos en tenant '{}': {}. "
                            + "Verifique que MariaDB esté activo para ese tenant.",
                    tenantId,
                    ex.getMessage()
            );
            log.debug("Detalle de migración de presupuestos en tenant '{}'", tenantId, ex);
        }
    }
}
