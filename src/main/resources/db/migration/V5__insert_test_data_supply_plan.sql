-- =====================================================
-- Script de Datos de Prueba: SupplyPlan
-- Fecha: 2025-01-XX
-- Descripción: Inserta datos de prueba para el módulo SupplyPlan
-- =====================================================

-- Insertar planes de abastecimiento de prueba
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
) VALUES 
-- Plan activo para 2025
('SP-TEST-001', 'Plan de Abastecimiento 2025', 'Plan anual de abastecimiento para el año 2025', 'user-001', 2025, 'ACTIVE', 
 DATE('2025-01-01'), DATE('2025-12-31'), 50000000.00, 15000000.00, NOW(), NOW()),

-- Plan en borrador para 2025
('SP-TEST-002', 'Plan de Abastecimiento 2025 - Borrador', 'Plan en borrador para revisión', 'user-002', 2025, 'DRAFT', 
 DATE('2025-01-01'), DATE('2025-12-31'), 30000000.00, 0.00, NOW(), NOW()),

-- Plan completado para 2024
('SP-TEST-003', 'Plan de Abastecimiento 2024', 'Plan completado del año anterior', 'user-001', 2024, 'COMPLETED', 
 DATE('2024-01-01'), DATE('2024-12-31'), 40000000.00, 40000000.00, NOW(), NOW()),

-- Plan cancelado
('SP-TEST-004', 'Plan Cancelado 2025', 'Plan que fue cancelado', 'user-003', 2025, 'CANCELLED', 
 DATE('2025-01-01'), DATE('2025-12-31'), 20000000.00, 5000000.00, NOW(), NOW());

-- Insertar items de plan de prueba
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
) VALUES 
-- Items para Plan 2025 Activo
('ITEM-TEST-001', 'SP-TEST-001', 'Equipos de Oficina', 'Adquisición de equipos de oficina y tecnología', 
 15000000.00, 5000000.00, DATE('2025-01-01'), DATE('2025-12-31'), true),

('ITEM-TEST-002', 'SP-TEST-001', 'Materiales de Construcción', 'Materiales para proyectos de construcción', 
 20000000.00, 8000000.00, DATE('2025-01-01'), DATE('2025-12-31'), true),

('ITEM-TEST-003', 'SP-TEST-001', 'Servicios de Consultoría', 'Servicios profesionales y consultoría', 
 15000000.00, 2000000.00, DATE('2025-01-01'), DATE('2025-12-31'), true),

-- Items para Plan 2025 Borrador
('ITEM-TEST-004', 'SP-TEST-002', 'Equipos Médicos', 'Adquisición de equipos médicos', 
 10000000.00, 0.00, DATE('2025-01-01'), DATE('2025-12-31'), true),

('ITEM-TEST-005', 'SP-TEST-002', 'Software y Licencias', 'Software empresarial y licencias', 
 20000000.00, 0.00, DATE('2025-01-01'), DATE('2025-12-31'), true),

-- Items para Plan 2024 Completado
('ITEM-TEST-006', 'SP-TEST-003', 'Equipos 2024', 'Equipos adquiridos en 2024', 
 20000000.00, 20000000.00, DATE('2024-01-01'), DATE('2024-12-31'), false),

('ITEM-TEST-007', 'SP-TEST-003', 'Materiales 2024', 'Materiales utilizados en 2024', 
 20000000.00, 20000000.00, DATE('2024-01-01'), DATE('2024-12-31'), false),

-- Items para Plan Cancelado
('ITEM-TEST-008', 'SP-TEST-004', 'Equipos Cancelados', 'Equipos del plan cancelado', 
 10000000.00, 3000000.00, DATE('2025-01-01'), DATE('2025-12-31'), false),

('ITEM-TEST-009', 'SP-TEST-004', 'Materiales Cancelados', 'Materiales del plan cancelado', 
 10000000.00, 2000000.00, DATE('2025-01-01'), DATE('2025-12-31'), false);

-- Insertar relaciones SupplyOrder-PlanItem de prueba
INSERT INTO supply_order_plan_item (
    id,
    supply_order_id,
    plan_item_id,
    percentage,
    allocated_amount,
    created_at,
    updated_at
) VALUES 
-- Relaciones para órdenes de prueba
('SOPI-TEST-001', 'SO-001', 'ITEM-TEST-001', 60.0, 3000000.00, NOW(), NOW()),
('SOPI-TEST-002', 'SO-001', 'ITEM-TEST-002', 40.0, 2000000.00, NOW(), NOW()),

('SOPI-TEST-003', 'SO-002', 'ITEM-TEST-002', 100.0, 5000000.00, NOW(), NOW()),

('SOPI-TEST-004', 'SO-003', 'ITEM-TEST-003', 50.0, 1000000.00, NOW(), NOW()),
('SOPI-TEST-005', 'SO-003', 'ITEM-TEST-001', 50.0, 1000000.00, NOW(), NOW()),

('SOPI-TEST-006', 'SO-004', 'ITEM-TEST-008', 100.0, 3000000.00, NOW(), NOW()),

('SOPI-TEST-007', 'SO-005', 'ITEM-TEST-006', 100.0, 1500000.00, NOW(), NOW());

-- =====================================================
-- Nota: Estos datos de prueba incluyen:
-- - 4 planes de abastecimiento con diferentes estados
-- - 9 items de plan distribuidos entre los planes
-- - 7 relaciones SupplyOrder-PlanItem
-- 
-- Los datos están diseñados para probar:
-- - Planes activos, borradores, completados y cancelados
-- - Items con diferentes niveles de presupuesto usado
-- - Relaciones con diferentes porcentajes
-- ===================================================== 