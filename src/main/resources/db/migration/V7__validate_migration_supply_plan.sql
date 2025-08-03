-- =====================================================
-- Script de Validación: Migración SupplyPlan
-- Fecha: 2025-01-XX
-- Descripción: Valida que la migración de SupplyOrderProject a SupplyOrderPlanItem fue exitosa
-- =====================================================

-- Crear tabla de reporte de validación
CREATE TEMPORARY TABLE migration_validation_report (
    validation_step VARCHAR(100),
    status VARCHAR(20),
    details TEXT,
    created_at TIMESTAMP DEFAULT NOW()
);

-- 1. Validar que existen datos migrados
INSERT INTO migration_validation_report (validation_step, status, details)
SELECT 
    'Datos migrados existen' as validation_step,
    CASE 
        WHEN COUNT(*) > 0 THEN 'PASS'
        ELSE 'FAIL'
    END as status,
    CONCAT('Encontrados ', COUNT(*), ' registros migrados') as details
FROM supply_order_plan_item 
WHERE id LIKE 'PLAN-ITEM-%';

-- 2. Validar que se crearon planes temporales
INSERT INTO migration_validation_report (validation_step, status, details)
SELECT 
    'Planes temporales creados' as validation_step,
    CASE 
        WHEN COUNT(*) > 0 THEN 'PASS'
        ELSE 'FAIL'
    END as status,
    CONCAT('Encontrados ', COUNT(*), ' planes temporales') as details
FROM supply_plan 
WHERE id LIKE 'SP-TEMP-%';

-- 3. Validar que se crearon items de plan
INSERT INTO migration_validation_report (validation_step, status, details)
SELECT 
    'Items de plan creados' as validation_step,
    CASE 
        WHEN COUNT(*) > 0 THEN 'PASS'
        ELSE 'FAIL'
    END as status,
    CONCAT('Encontrados ', COUNT(*), ' items de plan') as details
FROM supply_plan_item 
WHERE plan_id LIKE 'SP-TEMP-%';

-- 4. Validar integridad de presupuestos
INSERT INTO migration_validation_report (validation_step, status, details)
SELECT 
    'Integridad de presupuestos' as validation_step,
    CASE 
        WHEN COUNT(*) = 0 THEN 'PASS'
        ELSE 'FAIL'
    END as status,
    CONCAT('Encontrados ', COUNT(*), ' planes con inconsistencias de presupuesto') as details
FROM (
    SELECT sp.id, sp.total_budget, sp.used_budget, 
           COALESCE(SUM(spi.total_budget), 0) as items_total_budget,
           COALESCE(SUM(spi.used_budget), 0) as items_used_budget
    FROM supply_plan sp
    LEFT JOIN supply_plan_item spi ON sp.id = spi.plan_id
    WHERE sp.id LIKE 'SP-TEMP-%'
    GROUP BY sp.id, sp.total_budget, sp.used_budget
    HAVING sp.total_budget != COALESCE(SUM(spi.total_budget), 0)
       OR sp.used_budget != COALESCE(SUM(spi.used_budget), 0)
) inconsistent_budgets;

-- 5. Validar que todas las órdenes tienen relaciones
INSERT INTO migration_validation_report (validation_step, status, details)
SELECT 
    'Órdenes con relaciones' as validation_step,
    CASE 
        WHEN COUNT(*) = 0 THEN 'PASS'
        ELSE 'FAIL'
    END as status,
    CONCAT('Encontradas ', COUNT(*), ' órdenes sin relaciones migradas') as details
FROM supply_order so
WHERE EXISTS (
    SELECT 1 FROM supply_order_project sop WHERE sop.supply_order_id = so.id
)
AND NOT EXISTS (
    SELECT 1 FROM supply_order_plan_item sopi 
    WHERE sopi.supply_order_id = so.id AND sopi.id LIKE 'PLAN-ITEM-%'
);

-- 6. Validar porcentajes suman 100%
INSERT INTO migration_validation_report (validation_step, status, details)
SELECT 
    'Porcentajes válidos' as validation_step,
    CASE 
        WHEN COUNT(*) = 0 THEN 'PASS'
        ELSE 'FAIL'
    END as status,
    CONCAT('Encontradas ', COUNT(*), ' órdenes con porcentajes inválidos') as details
FROM (
    SELECT sopi.supply_order_id, SUM(sopi.percentage) as total_percentage
    FROM supply_order_plan_item sopi
    WHERE sopi.id LIKE 'PLAN-ITEM-%'
    GROUP BY sopi.supply_order_id
    HAVING ABS(SUM(sopi.percentage) - 100.0) > 0.01
) invalid_percentages;

-- Mostrar reporte de validación
SELECT 
    validation_step,
    status,
    details,
    created_at
FROM migration_validation_report
ORDER BY created_at;

-- Verificar si hay fallos
SELECT 
    CASE 
        WHEN COUNT(*) = 0 THEN 'VALIDACIÓN EXITOSA'
        ELSE CONCAT('VALIDACIÓN FALLIDA - ', COUNT(*), ' errores encontrados')
    END as validation_result
FROM migration_validation_report 
WHERE status = 'FAIL';

-- Limpiar tabla temporal
DROP TEMPORARY TABLE IF EXISTS migration_validation_report;

-- =====================================================
-- Nota: Este script debe ejecutarse después de la migración
-- para verificar que todos los datos fueron migrados correctamente.
-- 
-- Si hay fallos, revisar los detalles y corregir antes de
-- proceder con la limpieza de datos antiguos.
-- ===================================================== 