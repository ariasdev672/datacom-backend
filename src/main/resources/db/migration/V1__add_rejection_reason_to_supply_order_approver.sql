-- Migración para agregar el campo rejection_reason a la tabla sp_supply_order_approver
ALTER TABLE sp_supply_order_approver 
ADD COLUMN rejection_reason VARCHAR(500) NULL;

-- Comentario: Este campo almacenará el motivo del rechazo cuando un aprobador rechaza una solicitud
-- Solo debe tener valor cuando approved = false
-- Máximo 500 caracteres como se especifica en el plan 