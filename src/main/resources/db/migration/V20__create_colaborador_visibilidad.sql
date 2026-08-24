-- Configuración de visibilidad de componentes por colaborador.

CREATE TABLE IF NOT EXISTS colaborador_visibilidad (
    colaborador_id                          VARCHAR(36)  NOT NULL,
    visibilidad_crear_plan_abastecimiento   TINYINT(1)   NOT NULL DEFAULT 0,
    visibilidad_supply_plan_table           TINYINT(1)   NOT NULL DEFAULT 0,
    visibilidad_crear_rubros                TINYINT(1)   NOT NULL DEFAULT 0,
    visibilidad_budget_categorias_list      TINYINT(1)   NOT NULL DEFAULT 0,
    visibilidad_crear_requisicion_form_view TINYINT(1)   NOT NULL DEFAULT 0,
    visibilidad_requisiciones_list_view     TINYINT(1)   NOT NULL DEFAULT 0,
    created_at                              DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at                              DATETIME     NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (colaborador_id)
);
