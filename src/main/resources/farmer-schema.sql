CREATE TABLE IF NOT EXISTS farmers (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL UNIQUE,
    land_size VARCHAR(50),
    main_crop VARCHAR(100),
    irrigation_type VARCHAR(100),
    soil_type VARCHAR(100),
    farming_type VARCHAR(100),
    notes VARCHAR(1000),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    village_id BIGINT NOT NULL,
    created_by BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_farmers_village
        FOREIGN KEY (village_id) REFERENCES villages(id),
    CONSTRAINT fk_farmers_created_by
        FOREIGN KEY (created_by) REFERENCES users(id)
);
