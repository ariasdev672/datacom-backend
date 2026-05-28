CREATE TABLE IF NOT EXISTS budget_details (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    budget_id VARCHAR(36) NOT NULL,
    area_name VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    spent_amount DECIMAL(19, 2) NOT NULL,
    order_total DECIMAL(19, 2) NOT NULL,
    detail_date DATE NOT NULL,
    created_at DATETIME NULL,
    updated_at DATETIME NULL,
    CONSTRAINT fk_budget_details_budget FOREIGN KEY (budget_id) REFERENCES budgets (id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_budget_details_budget_id ON budget_details (budget_id);
