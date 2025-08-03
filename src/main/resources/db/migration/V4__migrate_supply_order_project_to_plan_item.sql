-- =====================================================
-- Script de Migración: SupplyOrderProject -> SupplyOrderPlanItem
-- Fecha: 2025-01-XX
-- Descripción: Migra datos existentes de SupplyOrderProject a SupplyOrderPlanItem
-- =====================================================

-- Crear tabla temporal para almacenar datos de migración
CREATE TEMPORARY TABLE temp_migration_data AS
SELECT 
    sop.id,
    sop.supply_order_id,
    sop.project_id,
    sop.percentage,
    sop.created_at,
    sop.updated_at,
    -- Generar ID único para el nuevo plan item
    CONCAT('PLAN-ITEM-', sop.id, '-', UNIX_TIMESTAMP()) as new_plan_item_id,
    -- Crear un plan de abastecimiento temporal basado en el proyecto
    CONCAT('SP-TEMP-', p.owner_id, '-', YEAR(CURDATE())) as temp_plan_id
FROM supply_order_project sop
LEFT JOIN project p ON sop.project_id = p.id;

-- Crear planes de abastecimiento temporales basados en proyectos existentes
INSERT INTO supply_plan (
    id,
    name,
    description,
    owner_id,
    year,
    status,
    start_date,
    end_date,
    total_budget,
    used_budget,
    created_at,
    updated_at
)
SELECT DISTINCT
    tmd.temp_plan_id,
    CONCAT('Plan Temporal - ', p.name),
    CONCAT('Plan temporal creado durante migración para proyecto: ', p.name),
    p.owner_id,
    YEAR(CURDATE()),
    'ACTIVE',
    DATE_SUB(CURDATE(), INTERVAL 1 YEAR),
    DATE_ADD(CURDATE(), INTERVAL 1 YEAR),
    1000000.00, -- Presupuesto temporal
    0.00,
    NOW(),
    NOW()
FROM temp_migration_data tmd
LEFT JOIN project p ON tmd.project_id = p.id
WHERE NOT EXISTS (
    SELECT 1 FROM supply_plan sp WHERE sp.id = tmd.temp_plan_id
);

-- Crear items de plan basados en proyectos
INSERT INTO supply_plan_item (
    id,
    plan_id,
    name,
    description,
    total_budget,
    used_budget,
    start_date,
    end_date,
    active
)
SELECT DISTINCT
    CONCAT('ITEM-', p.id, '-', UNIX_TIMESTAMP()),
    tmd.temp_plan_id,
    CONCAT('Item - ', p.name),
    CONCAT('Item de plan creado durante migración para proyecto: ', p.name),
    1000000.00, -- Presupuesto temporal
    0.00,
    DATE_SUB(CURDATE(), INTERVAL 1 YEAR),
    DATE_ADD(CURDATE(), INTERVAL 1 YEAR),
    true
FROM temp_migration_data tmd
LEFT JOIN project p ON tmd.project_id = p.id
WHERE NOT EXISTS (
    SELECT 1 FROM supply_plan_item spi WHERE spi.plan_id = tmd.temp_plan_id
);

-- Migrar SupplyOrderProject a SupplyOrderPlanItem
INSERT INTO supply_order_plan_item (
    id,
    supply_order_id,
    plan_item_id,
    percentage,
    allocated_amount,
    created_at,
    updated_at
)
SELECT 
    tmd.new_plan_item_id,
    tmd.supply_order_id,
    CONCAT('ITEM-', p.id, '-', UNIX_TIMESTAMP()),
    tmd.percentage,
    -- Calcular monto asignado basado en el total de la orden
    (tmd.percentage / 100.0) * COALESCE(so.total_amount, 0),
    tmd.created_at,
    tmd.updated_at
FROM temp_migration_data tmd
LEFT JOIN project p ON tmd.project_id = p.id
LEFT JOIN supply_order so ON tmd.supply_order_id = so.id;

-- Actualizar presupuesto usado en los items de plan
UPDATE supply_plan_item spi
SET used_budget = (
    SELECT COALESCE(SUM(sopi.allocated_amount), 0)
    FROM supply_order_plan_item sopi
    WHERE sopi.plan_item_id = spi.id
)
WHERE spi.id IN (
    SELECT DISTINCT sopi.plan_item_id 
    FROM supply_order_plan_item sopi
);

-- Actualizar presupuesto usado en los planes
UPDATE supply_plan sp
SET used_budget = (
    SELECT COALESCE(SUM(spi.used_budget), 0)
    FROM supply_plan_item spi
    WHERE spi.plan_id = sp.id
)
WHERE sp.id IN (
    SELECT DISTINCT spi.plan_id 
    FROM supply_plan_item spi
);

-- Crear índices para optimizar consultas
CREATE INDEX IF NOT EXISTS idx_supply_order_plan_item_supply_order_id 
ON supply_order_plan_item(supply_order_id);

CREATE INDEX IF NOT EXISTS idx_supply_order_plan_item_plan_item_id 
ON supply_order_plan_item(plan_item_id);

CREATE INDEX IF NOT EXISTS idx_supply_plan_item_plan_id 
ON supply_plan_item(plan_id);

-- Limpiar tabla temporal
DROP TEMPORARY TABLE IF EXISTS temp_migration_data;

-- =====================================================
-- Nota: La tabla supply_order_project se mantiene por ahora
-- para permitir rollback si es necesario. Se puede eliminar
-- después de verificar que la migración fue exitosa.
-- ===================================================== 