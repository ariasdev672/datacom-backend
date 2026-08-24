-- Módulo Purchase Service: órdenes de compra-servicio con compradores, proveedores y productos.

CREATE TABLE IF NOT EXISTS purchase_services (
    id          VARCHAR(36)  NOT NULL,
    active      TINYINT(1)   NOT NULL DEFAULT 1,
    created_at  DATETIME     NULL DEFAULT NULL,
    created_by  VARCHAR(255) NULL DEFAULT NULL,
    updated_at  DATETIME     NULL DEFAULT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS purchase_service_purchasers (
    purchase_service_id VARCHAR(36) NOT NULL,
    id_purchaser        VARCHAR(36) NOT NULL,
    CONSTRAINT fk_ps_purchaser FOREIGN KEY (purchase_service_id)
        REFERENCES purchase_services (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS purchase_service_proveedors (
    purchase_service_id VARCHAR(36) NOT NULL,
    id_proveedor        VARCHAR(36) NOT NULL,
    CONSTRAINT fk_ps_proveedor FOREIGN KEY (purchase_service_id)
        REFERENCES purchase_services (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS purchase_service_products (
    id                  VARCHAR(36)  NOT NULL,
    product_name        VARCHAR(150) NOT NULL,
    quantity            INT          NOT NULL DEFAULT 0,
    unit_price          DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    purchase_service_id VARCHAR(36)  NULL DEFAULT NULL,
    active              TINYINT(1)   NOT NULL DEFAULT 1,
    created_at          DATETIME     NULL DEFAULT NULL,
    created_by          VARCHAR(255) NULL DEFAULT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_ps_product_parent FOREIGN KEY (purchase_service_id)
        REFERENCES purchase_services (id) ON DELETE CASCADE
);

CREATE INDEX idx_ps_product_parent ON purchase_service_products (purchase_service_id);
