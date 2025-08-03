-- V3: Migración del Sistema de Niveles de Aprobación
-- Fecha: 2025-01-01
-- Descripción: Agrega tabla sp_user_approver y actualiza sp_supply_order para usar approval_level enum

-- ========================================
-- 1. CREAR TABLA DE APROBADORES
-- ========================================

CREATE TABLE sp_user_approver (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL COMMENT 'ID del usuario que necesita aprobadores',
    approver_user_id VARCHAR(36) NOT NULL COMMENT 'ID del usuario aprobador',
    approver_role VARCHAR(50) NOT NULL COMMENT 'Rol del aprobador: LIDER, SUBDIRECTOR_A_CARGO, SUBDIRECTOR_ADMINISTRATIVO',
    approver_name VARCHAR(150) NOT NULL COMMENT 'Nombre completo del aprobador',
    approver_email VARCHAR(255) NOT NULL COMMENT 'Email del aprobador',
    active TINYINT(1) DEFAULT 1 COMMENT 'Indica si la relación está activa',
    created_at VARCHAR(20) NULL,
    created_by VARCHAR(100) NULL,
    updated_at VARCHAR(20) NULL,
    updated_by VARCHAR(100) NULL,
    UNIQUE KEY uk_user_approver_role (user_id, approver_role),
    INDEX idx_user_approver_user_id (user_id),
    INDEX idx_user_approver_role (approver_role),
    INDEX idx_user_approver_active (active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Tabla de relaciones usuario-aprobador por rol';

-- ========================================
-- 2. DATOS DE EJEMPLO PARA TESTING
-- ========================================

INSERT INTO sp_user_approver (id, user_id, approver_user_id, approver_role, approver_name, approver_email, active, created_at, created_by) VALUES
-- Usuario de ejemplo: user123
(UUID(), 'enarvaez', 'lider123', 'LIDER', 'Juan Pérez - Líder Logística', 'juan.perez@empresa.com', 1, '2025-01-01 00:00:00', 'system'),
(UUID(), 'enarvaez', 'subdirector123', 'SUBDIRECTOR_A_CARGO', 'María García - Subdirectora a Cargo', 'maria.garcia@empresa.com', 1, '2025-01-01 00:00:00', 'system'),
(UUID(), 'enarvaez', 'subdir-admin123', 'SUBDIRECTOR_ADMINISTRATIVO', 'Carlos López - Subdirector Administrativo', 'carlos.lopez@empresa.com', 1, '2025-01-01 00:00:00', 'system'),

-- Usuario de ejemplo: user456  
(UUID(), 'user456', 'lider456', 'LIDER', 'Ana Martínez - Líder General', 'ana.martinez@empresa.com', 1, '2025-01-01 00:00:00', 'system'),
(UUID(), 'user456', 'subdirector456', 'SUBDIRECTOR_A_CARGO', 'Pedro Ramírez - Subdirector a Cargo', 'pedro.ramirez@empresa.com', 1, '2025-01-01 00:00:00', 'system'),
(UUID(), 'user456', 'subdir-admin456', 'SUBDIRECTOR_ADMINISTRATIVO', 'Laura Sánchez - Subdirectora Administrativa', 'laura.sanchez@empresa.com', 1, '2025-01-01 00:00:00', 'system');

-- ========================================
-- 3. ACTUALIZAR TABLA SUPPLY_ORDER
-- ========================================

-- Agregar nueva columna approval_level
ALTER TABLE sp_supply_order ADD COLUMN approval_level VARCHAR(30) NULL COMMENT 'Nivel de aprobación enum: CUANTIA_SIMPLE_LOGISTICA, CUANTIA_SIMPLE_GENERAL, MINIMA_CUANTIA';

-- ========================================
-- 4. MIGRAR DATOS EXISTENTES
-- ========================================

-- Mapear valores existentes de nivel_aprobacion a approval_level
-- Ajustar según los datos reales en la base de datos
UPDATE sp_supply_order 
SET approval_level = CASE 
    WHEN LOWER(nivel_aprobacion) LIKE '%Nivel 1%' OR LOWER(nivel_aprobacion) LIKE '%Nivel 1%' THEN 'CUANTIA_SIMPLE_LOGISTICA'
    WHEN LOWER(nivel_aprobacion) LIKE '%Nivel 2%' THEN 'CUANTIA_SIMPLE_GENERAL'
    WHEN LOWER(nivel_aprobacion) LIKE '%Nivel 3%' OR LOWER(nivel_aprobacion) LIKE '%Nivel 3%' OR LOWER(nivel_aprobacion) LIKE '%cuantía%' OR LOWER(nivel_aprobacion) LIKE '%cuantia%' THEN 'MINIMA_CUANTIA'
    ELSE 'CUANTIA_SIMPLE_GENERAL' -- Valor por defecto
END
WHERE nivel_aprobacion IS NOT NULL;

-- Para registros donde nivel_aprobacion es NULL, asignar un valor por defecto
UPDATE sp_supply_order 
SET approval_level = 'CUANTIA_SIMPLE_GENERAL'
WHERE approval_level IS NULL;

-- ========================================
-- 5. HACER COLUMNA NOT NULL
-- ========================================

-- Hacer la nueva columna NOT NULL después de migrar los datos
ALTER TABLE sp_supply_order MODIFY COLUMN approval_level VARCHAR(30) NOT NULL COMMENT 'Nivel de aprobación enum: CUANTIA_SIMPLE_LOGISTICA, CUANTIA_SIMPLE_GENERAL, MINIMA_CUANTIA';

-- Agregar índice para mejorar performance
ALTER TABLE sp_supply_order ADD INDEX idx_approval_level (approval_level);

-- ========================================
-- 6. ELIMINAR COLUMNA ANTIGUA (OPCIONAL)
-- ========================================

-- NOTA: Comentado por seguridad - descomentar después de validar que todo funciona correctamente
-- ALTER TABLE sp_supply_order DROP COLUMN nivel_aprobacion;

-- ========================================
-- 7. VERIFICACIONES DE INTEGRIDAD
-- ========================================

-- Verificar que todos los registros tienen approval_level válido
-- Esta query debe retornar 0 registros
SELECT COUNT(*) as registros_invalidos 
FROM sp_supply_order 
WHERE approval_level NOT IN ('CUANTIA_SIMPLE_LOGISTICA', 'CUANTIA_SIMPLE_GENERAL', 'MINIMA_CUANTIA');

-- Verificar distribución de niveles migrados
SELECT 
    approval_level,
    COUNT(*) as cantidad,
    ROUND(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM sp_supply_order), 2) as porcentaje
FROM sp_supply_order 
GROUP BY approval_level 
ORDER BY cantidad DESC; 