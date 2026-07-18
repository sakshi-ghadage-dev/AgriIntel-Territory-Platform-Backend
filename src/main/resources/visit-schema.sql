CREATE TABLE IF NOT EXISTS visits (
    id BIGSERIAL PRIMARY KEY,
    contact_type VARCHAR(20) NOT NULL,
    farmer_id BIGINT,
    dealer_id BIGINT,
    village_id BIGINT NOT NULL,
    visited_by BIGINT NOT NULL,
    visit_date DATE NOT NULL,
    visit_time TIME,
    visit_type VARCHAR(100) NOT NULL,
    purpose VARCHAR(200) NOT NULL,
    notes VARCHAR(1000),
    feedback VARCHAR(1000),
    demand_observation VARCHAR(1000),
    competitor_observation VARCHAR(1000),
    follow_up_required BOOLEAN NOT NULL DEFAULT FALSE,
    follow_up_date DATE,
    follow_up_notes VARCHAR(1000),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_visits_farmer
        FOREIGN KEY (farmer_id) REFERENCES farmers(id),
    CONSTRAINT fk_visits_dealer
        FOREIGN KEY (dealer_id) REFERENCES dealers(id),
    CONSTRAINT fk_visits_village
        FOREIGN KEY (village_id) REFERENCES villages(id),
    CONSTRAINT fk_visits_visited_by
        FOREIGN KEY (visited_by) REFERENCES users(id),
    CONSTRAINT ck_visits_contact_target
        CHECK (
            (contact_type = 'FARMER' AND farmer_id IS NOT NULL AND dealer_id IS NULL)
            OR
            (contact_type = 'DEALER' AND dealer_id IS NOT NULL AND farmer_id IS NULL)
        )
);
