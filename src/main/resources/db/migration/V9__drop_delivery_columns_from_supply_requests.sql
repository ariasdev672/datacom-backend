-- V9: Eliminar columnas de "Datos de la entrega" de la tabla supply_requests
-- Estas columnas ya no se utilizan en el formulario de solicitud de abastecimiento.

ALTER TABLE supply_requests
  DROP COLUMN IF EXISTS departamento,
  DROP COLUMN IF EXISTS municipio,
  DROP COLUMN IF EXISTS direccion,
  DROP COLUMN IF EXISTS contacto,
  DROP COLUMN IF EXISTS telefono,
  DROP COLUMN IF EXISTS fecha_entrega,
  DROP COLUMN IF EXISTS requiere_flete,
  DROP COLUMN IF EXISTS garantias;
