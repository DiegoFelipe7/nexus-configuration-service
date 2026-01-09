CREATE TABLE insurances (
                            id UUID PRIMARY KEY,
                            name VARCHAR(150) NOT NULL,
                            policy_number VARCHAR(100) NULL,
                            type VARCHAR(30) NOT NULL,
                            active BOOLEAN NOT NULL DEFAULT TRUE,
                            created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
