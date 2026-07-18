CREATE TABLE IF NOT EXISTS dealers (
    id BIGSERIAL PRIMARY KEY,
    owner_name VARCHAR(100) NOT NULL,
    shop_name VARCHAR(150) NOT NULL,
    phone VARCHAR(15) NOT NULL UNIQUE,
    address VARCHAR(300),
    influence_level VARCHAR(50),
    market_position VARCHAR(50),
    products_sold VARCHAR(500),
    notes VARCHAR(1000),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    village_id BIGINT NOT NULL,
    created_by BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_dealers_village
        FOREIGN KEY (village_id) REFERENCES villages(id),
    CONSTRAINT fk_dealers_created_by
        FOREIGN KEY (created_by) REFERENCES users(id)
);
