CREATE TABLE IF NOT EXISTS feedback (
    id BIGSERIAL PRIMARY KEY,
    contact_type VARCHAR(20) NOT NULL,
    farmer_id BIGINT,
    dealer_id BIGINT,
    visit_id BIGINT,
    village_id BIGINT NOT NULL,
    recorded_by BIGINT NOT NULL,
    feedback_type VARCHAR(100) NOT NULL,
    rating INTEGER NOT NULL,
    comments VARCHAR(1000) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_feedback_farmer FOREIGN KEY (farmer_id) REFERENCES farmers(id),
    CONSTRAINT fk_feedback_dealer FOREIGN KEY (dealer_id) REFERENCES dealers(id),
    CONSTRAINT fk_feedback_visit FOREIGN KEY (visit_id) REFERENCES visits(id),
    CONSTRAINT fk_feedback_village FOREIGN KEY (village_id) REFERENCES villages(id),
    CONSTRAINT fk_feedback_recorded_by FOREIGN KEY (recorded_by) REFERENCES users(id),
    CONSTRAINT ck_feedback_rating CHECK (rating BETWEEN 1 AND 5),
    CONSTRAINT ck_feedback_contact_target CHECK (
        (contact_type = 'FARMER' AND farmer_id IS NOT NULL AND dealer_id IS NULL)
        OR
        (contact_type = 'DEALER' AND dealer_id IS NOT NULL AND farmer_id IS NULL)
    )
);

CREATE TABLE IF NOT EXISTS demand_observations (
    id BIGSERIAL PRIMARY KEY,
    contact_type VARCHAR(20) NOT NULL,
    farmer_id BIGINT,
    dealer_id BIGINT,
    visit_id BIGINT,
    village_id BIGINT NOT NULL,
    recorded_by BIGINT NOT NULL,
    product_name VARCHAR(150) NOT NULL,
    category VARCHAR(100),
    estimated_quantity VARCHAR(100),
    urgency VARCHAR(30),
    notes VARCHAR(1000),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_demand_farmer FOREIGN KEY (farmer_id) REFERENCES farmers(id),
    CONSTRAINT fk_demand_dealer FOREIGN KEY (dealer_id) REFERENCES dealers(id),
    CONSTRAINT fk_demand_visit FOREIGN KEY (visit_id) REFERENCES visits(id),
    CONSTRAINT fk_demand_village FOREIGN KEY (village_id) REFERENCES villages(id),
    CONSTRAINT fk_demand_recorded_by FOREIGN KEY (recorded_by) REFERENCES users(id),
    CONSTRAINT ck_demand_contact_target CHECK (
        (contact_type = 'FARMER' AND farmer_id IS NOT NULL AND dealer_id IS NULL)
        OR
        (contact_type = 'DEALER' AND dealer_id IS NOT NULL AND farmer_id IS NULL)
    )
);

CREATE TABLE IF NOT EXISTS competitor_observations (
    id BIGSERIAL PRIMARY KEY,
    contact_type VARCHAR(20) NOT NULL,
    farmer_id BIGINT,
    dealer_id BIGINT,
    visit_id BIGINT,
    village_id BIGINT NOT NULL,
    recorded_by BIGINT NOT NULL,
    competitor_name VARCHAR(150) NOT NULL,
    product_name VARCHAR(150),
    activity_type VARCHAR(100),
    price_offer VARCHAR(100),
    observation VARCHAR(1000) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_competitor_farmer FOREIGN KEY (farmer_id) REFERENCES farmers(id),
    CONSTRAINT fk_competitor_dealer FOREIGN KEY (dealer_id) REFERENCES dealers(id),
    CONSTRAINT fk_competitor_visit FOREIGN KEY (visit_id) REFERENCES visits(id),
    CONSTRAINT fk_competitor_village FOREIGN KEY (village_id) REFERENCES villages(id),
    CONSTRAINT fk_competitor_recorded_by FOREIGN KEY (recorded_by) REFERENCES users(id),
    CONSTRAINT ck_competitor_contact_target CHECK (
        (contact_type = 'FARMER' AND farmer_id IS NOT NULL AND dealer_id IS NULL)
        OR
        (contact_type = 'DEALER' AND dealer_id IS NOT NULL AND farmer_id IS NULL)
    )
);
