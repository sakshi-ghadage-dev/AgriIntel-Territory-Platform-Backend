CREATE TABLE IF NOT EXISTS follow_ups (
    id BIGSERIAL PRIMARY KEY,
    contact_type VARCHAR(20) NOT NULL,
    farmer_id BIGINT,
    dealer_id BIGINT,
    visit_id BIGINT,
    village_id BIGINT NOT NULL,
    assigned_to BIGINT NOT NULL,
    due_date DATE NOT NULL,
    reason VARCHAR(500) NOT NULL,
    priority VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL,
    completion_notes VARCHAR(1000),
    completed_at TIMESTAMP,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_follow_ups_farmer
        FOREIGN KEY (farmer_id) REFERENCES farmers(id),
    CONSTRAINT fk_follow_ups_dealer
        FOREIGN KEY (dealer_id) REFERENCES dealers(id),
    CONSTRAINT fk_follow_ups_visit
        FOREIGN KEY (visit_id) REFERENCES visits(id),
    CONSTRAINT fk_follow_ups_village
        FOREIGN KEY (village_id) REFERENCES villages(id),
    CONSTRAINT fk_follow_ups_assigned_to
        FOREIGN KEY (assigned_to) REFERENCES users(id),
    CONSTRAINT ck_follow_ups_contact_target
        CHECK (
            (contact_type = 'FARMER' AND farmer_id IS NOT NULL AND dealer_id IS NULL)
            OR
            (contact_type = 'DEALER' AND dealer_id IS NOT NULL AND farmer_id IS NULL)
        ),
    CONSTRAINT ck_follow_ups_priority
        CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH')),
    CONSTRAINT ck_follow_ups_status
        CHECK (status IN ('PENDING', 'COMPLETED', 'CANCELLED'))
);
