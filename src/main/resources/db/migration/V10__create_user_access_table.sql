-- ============================================================================
-- V10: Creación de tabla user_access
-- Propósito: gestionar credenciales y opciones de seguridad por colaborador.
-- Nota: collaborator_id es VARCHAR(36) porque colaboradores.id es UUID String
--       en el modelo existente (NO Long como sugería la spec original).
-- ============================================================================

CREATE TABLE IF NOT EXISTS user_access (
    id                      BIGINT       NOT NULL AUTO_INCREMENT,
    collaborator_id         VARCHAR(36)  NOT NULL,
    username                VARCHAR(80)  NOT NULL,
    password_hash           VARCHAR(255) NOT NULL,
    access_token            VARCHAR(50),
    active                  TINYINT(1)   NOT NULL DEFAULT 1,
    force_password_change   TINYINT(1)   NOT NULL DEFAULT 1,
    send_welcome_email      TINYINT(1)   NOT NULL DEFAULT 0,
    require_mfa             TINYINT(1)   NOT NULL DEFAULT 0,
    access_status           VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE',
    created_at              DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by              VARCHAR(36),
    last_login              DATETIME     NULL,
    token_generated_at      DATETIME     NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_user_access_username UNIQUE (username),
    CONSTRAINT uk_user_access_collaborator UNIQUE (collaborator_id),
    CONSTRAINT chk_access_status CHECK (access_status IN ('ACTIVE', 'BLOCKED', 'PENDING_CHANGE'))
);

CREATE INDEX idx_user_access_username       ON user_access (username);
CREATE INDEX idx_user_access_collaborator   ON user_access (collaborator_id);
CREATE INDEX idx_user_access_status         ON user_access (access_status);
