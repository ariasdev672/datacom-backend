-- Solicitud / requerimiento de viaje (transporte administrativo).
-- Codigo único humano-readable generado por la aplicación al persistir.

CREATE TABLE IF NOT EXISTS solicitud_requerimiento_viaje (
    id                               BIGINT       NOT NULL AUTO_INCREMENT,
    codigo                           VARCHAR(48)  NOT NULL,
    fecha_solicitud                  DATE         NOT NULL,
    nombre_empleado                  VARCHAR(200) NOT NULL,
    cedula                           VARCHAR(32)  NOT NULL,
    correo_electronico               VARCHAR(160) NOT NULL,
    celular                          VARCHAR(32)  NOT NULL,
    motivo_viaje                     VARCHAR(500) NOT NULL,
    fecha_viaje_ida                  DATE         NOT NULL,
    fecha_regreso                    DATE         NOT NULL,
    lugar_recogida                   VARCHAR(300) NOT NULL,
    horario_sugerido_ida             VARCHAR(16)  NOT NULL,
    ruta_ida                         VARCHAR(500) NOT NULL,
    ruta_regreso                     VARCHAR(500) NOT NULL,
    ruta_vuelta                      VARCHAR(500) NOT NULL,
    pernoctan                        TINYINT(1)   NOT NULL DEFAULT 0,
    tipo_transporte                  VARCHAR(24)  NOT NULL,
    lugar_recogida_regreso           VARCHAR(300) NOT NULL,
    horario_sugerido_regreso         VARCHAR(16)  NOT NULL,
    proyecto_centro_costo             VARCHAR(300) NOT NULL,
    observaciones                    TEXT,
    created_at                       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_srv_codigo UNIQUE (codigo),
    CONSTRAINT chk_srv_transporte CHECK (tipo_transporte IN ('TERRESTRE', 'AEREO'))
);

CREATE INDEX idx_srv_fecha_solicitud ON solicitud_requerimiento_viaje (fecha_solicitud);
