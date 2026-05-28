-- =============================================================
-- V9__create_permissions_tables.sql
-- Módulo: Gestión de permisos granulares por trabajador
-- Patrón: Trabajador → Módulo → Acción (tabla intermedia única)
-- Compatible con MariaDB / MySQL (motor InnoDB, charset utf8mb4)
-- =============================================================

-- -------------------------------------------------------------
-- Tabla: workers
-- Trabajadores que pueden recibir permisos sobre módulos
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS workers (
    id          BIGINT NOT NULL AUTO_INCREMENT,
    code        VARCHAR(20)  NOT NULL,
    full_name   VARCHAR(150) NOT NULL,
    email       VARCHAR(100) NOT NULL,
    position    VARCHAR(100) NULL,
    department  VARCHAR(100) NULL,
    active      TINYINT(1)   NOT NULL DEFAULT 1,
    PRIMARY KEY (id),
    UNIQUE KEY uk_workers_code  (code),
    UNIQUE KEY uk_workers_email (email),
    KEY idx_workers_full_name (full_name),
    KEY idx_workers_active    (active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- -------------------------------------------------------------
-- Tabla: modules
-- Catálogo de módulos del sistema sobre los que se otorgan permisos
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS modules (
    id            BIGINT NOT NULL AUTO_INCREMENT,
    code          VARCHAR(50)  NOT NULL,
    name          VARCHAR(100) NOT NULL,
    description   VARCHAR(255) NULL,
    icon          VARCHAR(50)  NULL,
    display_order INT          NOT NULL DEFAULT 0,
    active        TINYINT(1)   NOT NULL DEFAULT 1,
    PRIMARY KEY (id),
    UNIQUE KEY uk_modules_code (code),
    KEY idx_modules_display_order (display_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- -------------------------------------------------------------
-- Tabla: module_actions
-- Acciones posibles dentro de cada módulo (READ, CREATE, ...)
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS module_actions (
    id            BIGINT NOT NULL AUTO_INCREMENT,
    module_id     BIGINT NOT NULL,
    code          VARCHAR(50) NOT NULL,
    label         VARCHAR(80) NOT NULL,
    display_order INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY uk_module_action_code (module_id, code),
    KEY idx_module_actions_module (module_id),
    CONSTRAINT fk_module_actions_module FOREIGN KEY (module_id)
        REFERENCES modules (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- -------------------------------------------------------------
-- Tabla: worker_permissions
-- Permisos efectivamente otorgados (trabajador, módulo, acción)
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS worker_permissions (
    id          BIGINT NOT NULL AUTO_INCREMENT,
    worker_id   BIGINT NOT NULL,
    module_id   BIGINT NOT NULL,
    action_id   BIGINT NOT NULL,
    granted_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    granted_by  BIGINT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_worker_module_action (worker_id, module_id, action_id),
    KEY idx_wp_worker (worker_id),
    KEY idx_wp_action (action_id),
    CONSTRAINT fk_wp_worker     FOREIGN KEY (worker_id)
        REFERENCES workers (id) ON DELETE CASCADE,
    CONSTRAINT fk_wp_module     FOREIGN KEY (module_id)
        REFERENCES modules (id) ON DELETE CASCADE,
    CONSTRAINT fk_wp_action     FOREIGN KEY (action_id)
        REFERENCES module_actions (id) ON DELETE CASCADE,
    CONSTRAINT fk_wp_granted_by FOREIGN KEY (granted_by)
        REFERENCES workers (id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================================
-- DATOS SEMILLA: Módulos del sistema
-- =============================================================
INSERT INTO modules (code, name, description, icon, display_order, active) VALUES
    ('REQUESTS',    'Solicitudes',  'Gestión de solicitudes internas',     'description',     1, 1),
    ('INVENTORY',   'Inventario',   'Control y gestión de inventarios',    'inventory_2',     2, 1),
    ('CONTRACTING', 'Contratación', 'Procesos de contratación de personal','people',          3, 1),
    ('PURCHASES',   'Compras',      'Compras y órdenes de compra',         'shopping_cart',   4, 1),
    ('REPORTES',    'Reportes',     'Reportes y analítica del sistema',    'insights',        5, 1);

-- Nota: usamos 'REPORTES' como code para evitar colisión con
-- 'REPORTS' en caso de futuras integraciones (mantiene la
-- semántica solicitada en el prompt: módulo "Reportes").

-- =============================================================
-- DATOS SEMILLA: Acciones por módulo (mismas 6 acciones por cada módulo)
-- =============================================================
INSERT INTO module_actions (module_id, code, label, display_order)
SELECT m.id, a.code, a.label, a.display_order
FROM modules m
JOIN (
    SELECT 'READ'      AS code, 'Ver formularios' AS label, 1 AS display_order
    UNION ALL SELECT 'CREATE',    'Crear',        2
    UNION ALL SELECT 'UPDATE',    'Actualizar',   3
    UNION ALL SELECT 'DELETE',    'Eliminar',     4
    UNION ALL SELECT 'VALIDATE',  'Validar',      5
    UNION ALL SELECT 'AUTHORIZE', 'Autorizar',    6
) a ON 1 = 1
WHERE m.code IN ('REQUESTS','INVENTORY','CONTRACTING','PURCHASES','REPORTES');
