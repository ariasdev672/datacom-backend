package co.com.datacom.config.multitenant;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import javax.sql.DataSource;

public class MultitenantDataSource extends AbstractRoutingDataSource {

    private String defaultTenant;
    private DataSource fallbackDataSource;

    public void setDefaultTenant(String defaultTenant) {
        this.defaultTenant = defaultTenant;
    }

    public void setFallbackDataSource(DataSource fallbackDataSource) {
        this.fallbackDataSource = fallbackDataSource;
    }

    @Override
    protected String determineCurrentLookupKey() {
        String tenant = TenantContext.getCurrentTenant();
        if (tenant == null || tenant.isBlank()) {
            return defaultTenant;
        }
        return tenant;
    }

    @Override
    protected DataSource determineTargetDataSource() {
        Object lookupKey = determineCurrentLookupKey();
        if (lookupKey != null) {
            DataSource ds = (DataSource) this.getResolvedDataSources().get(lookupKey);
            if (ds != null) {
                return ds;
            }
        }
        if (fallbackDataSource != null) {
            return fallbackDataSource;
        }
        return super.determineTargetDataSource();
    }
}
