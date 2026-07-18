CREATE TABLE IF NOT EXISTS territories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    district VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS territory_officers (
    territory_id BIGINT NOT NULL,
    officer_id BIGINT NOT NULL,
    PRIMARY KEY (territory_id, officer_id),
    CONSTRAINT fk_territory_officers_territory
        FOREIGN KEY (territory_id) REFERENCES territories(id) ON DELETE CASCADE,
    CONSTRAINT fk_territory_officers_officer
        FOREIGN KEY (officer_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS villages (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    main_crop VARCHAR(100),
    pincode VARCHAR(10),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    territory_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_villages_territory
        FOREIGN KEY (territory_id) REFERENCES territories(id) ON DELETE CASCADE,
    CONSTRAINT uk_villages_name_territory UNIQUE (name, territory_id)
);
