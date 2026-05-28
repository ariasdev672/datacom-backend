-- Elimina el módulo de tipos de presupuesto y su referencia en presupuestos
ALTER TABLE budgets DROP COLUMN IF EXISTS budget_type_id;

DROP TABLE IF EXISTS budget_types;
