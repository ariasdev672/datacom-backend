-- Agrega campos para flujo de abastecimiento, proveedor y recibo de satisfacción en sp_supply_order

ALTER TABLE sp_supply_order
    ADD COLUMN proc_status VARCHAR(20) NULL AFTER notes,
    ADD COLUMN proc_assignee_user_id VARCHAR(100) NULL AFTER proc_status,
    ADD COLUMN proc_assignment_date DATETIME NULL AFTER proc_assignee_user_id,
    -- Datos del proveedor (SupplierInfo)
    ADD COLUMN supplier_id VARCHAR(100) NULL AFTER proc_assignment_date,
    ADD COLUMN supplier_name VARCHAR(255) NULL AFTER supplier_id,
    ADD COLUMN supplier_nit VARCHAR(50) NULL AFTER supplier_name,
    ADD COLUMN supplier_contact_name VARCHAR(150) NULL AFTER supplier_nit,
    ADD COLUMN supplier_email VARCHAR(150) NULL AFTER supplier_contact_name,
    ADD COLUMN supplier_phone VARCHAR(50) NULL AFTER supplier_email,
    ADD COLUMN supplier_address VARCHAR(255) NULL AFTER supplier_phone,
    -- Recibo de satisfacción (SatisfactionReceipt)
    ADD COLUMN receipt_received_at DATETIME NULL AFTER supplier_address,
    ADD COLUMN receipt_accepted TINYINT(1) NULL AFTER receipt_received_at,
    ADD COLUMN receipt_rating INT NULL AFTER receipt_accepted,
    ADD COLUMN receipt_comments TEXT NULL AFTER receipt_rating,
    ADD COLUMN receipt_owner_user_id VARCHAR(100) NULL AFTER receipt_comments;

-- Índices útiles para consultas operativas
CREATE INDEX idx_sp_order_proc_assignee ON sp_supply_order (proc_assignee_user_id);
CREATE INDEX idx_sp_order_proc_status ON sp_supply_order (proc_status);

-- Inicializa estado operativo en UNASSIGNED para registros existentes (opcional)
UPDATE sp_supply_order SET proc_status = 'UNASSIGNED' WHERE proc_status IS NULL;


