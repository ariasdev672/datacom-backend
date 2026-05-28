-- Estados: APROBACION (Aprobación), REVISION (Revisión), RECHAZADA (Rechazada).
-- Al crear, el backend fija REVISION por defecto.

ALTER TABLE solicitud_requerimiento_viaje
    ADD COLUMN estado VARCHAR(32) NOT NULL DEFAULT 'REVISION' AFTER observaciones;

ALTER TABLE solicitud_requerimiento_viaje
    ADD CONSTRAINT chk_srv_estado CHECK (estado IN ('APROBACION', 'REVISION', 'RECHAZADA'));

CREATE INDEX idx_srv_estado ON solicitud_requerimiento_viaje (estado);
