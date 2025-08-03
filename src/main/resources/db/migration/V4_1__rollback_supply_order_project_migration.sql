-- =====================================================
-- Script de Rollback: SupplyOrderPlanItem -> SupplyOrderProject
-- Fecha: 2025-01-XX
-- Descripción: Revierte la migración de SupplyOrderPlanItem a SupplyOrderProject
-- =====================================================

-- Eliminar índices creados durante la migración
DROP INDEX IF EXISTS idx_supply_order_plan_item_supply_order_id;
DROP INDEX IF EXISTS idx_supply_order_plan_item_plan_item_id;
DROP INDEX IF EXISTS idx_supply_plan_item_plan_id;

-- Eliminar datos migrados de SupplyOrderPlanItem
DELETE FROM supply_order_plan_item 
WHERE id LIKE 'PLAN-ITEM-%';

-- Eliminar items de plan creados durante la migración
DELETE FROM supply_plan_item 
WHERE id LIKE 'ITEM-%' 
AND plan_id LIKE 'SP-TEMP-%';

-- Eliminar planes temporales creados durante la migración
DELETE FROM supply_plan 
WHERE id LIKE 'SP-TEMP-%';

-- =====================================================
-- Nota: Este script elimina solo los datos creados durante la migración.
-- Los datos originales en supply_order_project se mantienen intactos.
-- ===================================================== 