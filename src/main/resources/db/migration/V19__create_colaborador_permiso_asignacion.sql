-- Asignación de permisos operativos por colaborador y departamento.

CREATE TABLE IF NOT EXISTS colaborador_permiso_asignacion (
    id                              BIGINT       NOT NULL AUTO_INCREMENT,
    colaborador_id                  VARCHAR(36)  NOT NULL,
    departamento_id                 BIGINT       NOT NULL,
    permiso_compras                 TINYINT(1)   NOT NULL DEFAULT 0,
    permiso_aprobaciones            TINYINT(1)   NOT NULL DEFAULT 0,
    permiso_creacion_usuarios       TINYINT(1)   NOT NULL DEFAULT 0,
    permiso_eliminacion_usuarios    TINYINT(1)   NOT NULL DEFAULT 0,
    permiso_eliminacion_compras     TINYINT(1)   NOT NULL DEFAULT 0,
    permiso_eliminacion_solicitudes TINYINT(1)   NOT NULL DEFAULT 0,
    created_at                      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at                      DATETIME     NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_colab_perm_dept UNIQUE (colaborador_id, departamento_id),
    CONSTRAINT fk_colab_perm_dept FOREIGN KEY (departamento_id)
        REFERENCES departments (id) ON DELETE CASCADE
);

CREATE INDEX idx_colab_perm_colaborador ON colaborador_permiso_asignacion (colaborador_id);
CREATE INDEX idx_colab_perm_departamento ON colaborador_permiso_asignacion (departamento_id);
