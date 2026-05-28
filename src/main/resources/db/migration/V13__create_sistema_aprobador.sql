-- Aprobadores del sistema por colaborador: permisos de aprobación (crear / actualizar / eliminar).
-- Un registro por colaborador (upsert vía API).

CREATE TABLE IF NOT EXISTS sistema_aprobador (
    id                      BIGINT       NOT NULL AUTO_INCREMENT,
    collaborator_id         VARCHAR(36)  NOT NULL,
    puede_crear             TINYINT(1)   NOT NULL DEFAULT 0,
    puede_actualizar        TINYINT(1)   NOT NULL DEFAULT 0,
    puede_eliminar          TINYINT(1)   NOT NULL DEFAULT 0,
    created_at              DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at              DATETIME     NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_sistema_aprobador_collab UNIQUE (collaborator_id)
);

CREATE INDEX idx_sistema_aprobador_collab ON sistema_aprobador (collaborator_id);
