-- Condiciones de forma de pago acordadas con el proveedor (tercero)
ALTER TABLE tercero_domain
    ADD COLUMN forma_pago_tipo VARCHAR(50) NULL AFTER titular_cuenta,
    ADD COLUMN dias_credito INT NULL AFTER forma_pago_tipo,
    ADD COLUMN numero_cuotas INT NULL AFTER dias_credito,
    ADD COLUMN meses_plazo INT NULL AFTER numero_cuotas,
    ADD COLUMN meses_pago VARCHAR(64) NULL AFTER meses_plazo;
