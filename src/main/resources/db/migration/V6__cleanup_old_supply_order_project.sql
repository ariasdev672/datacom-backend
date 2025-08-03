-- =====================================================
-- Script de Limpieza: SupplyOrderProject
-- Fecha: 2025-01-XX
-- Descripción: Limpia datos antiguos de SupplyOrderProject después de migración exitosa
-- =====================================================

-- Verificar que la migración fue exitosa antes de limpiar
-- Solo ejecutar si existen datos en supply_order_plan_item
DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM supply_order_plan_item LIMIT 1) THEN
        -- Eliminar datos antiguos de SupplyOrderProject
        DELETE FROM supply_order_project;
        
        -- Eliminar la tabla supply_order_project (opcional)
        -- DROP TABLE IF EXISTS supply_order_project;
        
        RAISE NOTICE 'Limpieza de datos antiguos completada exitosamente';
    ELSE
        RAISE EXCEPTION 'No se encontraron datos migrados. Verificar migración antes de limpiar.';
    END IF;
END $$;

-- =====================================================
-- Nota: Este script debe ejecutarse SOLO después de verificar
-- que la migración fue exitosa y que los datos están correctos.
-- 
-- Para verificar antes de ejecutar:
-- 1. SELECT COUNT(*) FROM supply_order_plan_item;
-- 2. SELECT COUNT(*) FROM supply_order_project;
-- 3. Verificar que los datos migrados son correctos
-- ===================================================== 