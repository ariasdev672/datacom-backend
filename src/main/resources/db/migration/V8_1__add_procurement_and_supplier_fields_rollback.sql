-- Rollback de V8__add_procurement_and_supplier_fields.sql

ALTER TABLE sp_supply_order
    DROP COLUMN IF EXISTS receipt_owner_user_id,
    DROP COLUMN IF EXISTS receipt_comments,
    DROP COLUMN IF EXISTS receipt_rating,
    DROP COLUMN IF EXISTS receipt_accepted,
    DROP COLUMN IF EXISTS receipt_received_at,
    DROP COLUMN IF EXISTS supplier_address,
    DROP COLUMN IF EXISTS supplier_phone,
    DROP COLUMN IF EXISTS supplier_email,
    DROP COLUMN IF EXISTS supplier_contact_name,
    DROP COLUMN IF EXISTS supplier_nit,
    DROP COLUMN IF EXISTS supplier_name,
    DROP COLUMN IF EXISTS supplier_id,
    DROP COLUMN IF EXISTS proc_assignment_date,
    DROP COLUMN IF EXISTS proc_assignee_user_id,
    DROP COLUMN IF EXISTS proc_status;

DROP INDEX IF EXISTS idx_sp_order_proc_assignee ON sp_supply_order;
DROP INDEX IF EXISTS idx_sp_order_proc_status ON sp_supply_order;


