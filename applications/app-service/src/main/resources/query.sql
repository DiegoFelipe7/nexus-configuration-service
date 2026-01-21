CREATE TABLE document_types (
                                id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                code VARCHAR(50) NOT NULL UNIQUE,
                                name VARCHAR(150) NOT NULL,
                                description TEXT,
                                active BOOLEAN NOT NULL DEFAULT true,
                                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE insurances (
                            id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                            name VARCHAR(150) NOT NULL,
                            policy_number VARCHAR(100) NOT NULL UNIQUE,
                            type VARCHAR(50) NOT NULL,
                            active BOOLEAN NOT NULL DEFAULT true,
                            created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE medical_centers (
                                 id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                 nit VARCHAR(50) NOT NULL UNIQUE,
                                 center_type VARCHAR(50) NOT NULL,
                                 name VARCHAR(150) NOT NULL,
                                 email VARCHAR(150),
                                 phone VARCHAR(50),
                                 description TEXT,
                                 address VARCHAR(255),
                                 country VARCHAR(100),
                                 city VARCHAR(100),
                                 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                 updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE medical_center_branches (
                                         id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                         medical_center_id UUID NOT NULL,
                                         name VARCHAR(150) NOT NULL,
                                         address VARCHAR(255) NOT NULL,
                                         city VARCHAR(100) NOT NULL,
                                         country VARCHAR(100) NOT NULL,
                                         phone VARCHAR(50),
                                         email VARCHAR(150),
                                         active BOOLEAN NOT NULL DEFAULT true,
                                         created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                         updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                                         CONSTRAINT fk_branch_center
                                             FOREIGN KEY (medical_center_id)
                                                 REFERENCES medical_centers(id)
                                                 ON DELETE CASCADE
);


CREATE TABLE medical_services (
                                  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                  code VARCHAR(50) NOT NULL UNIQUE,
                                  name VARCHAR(150) NOT NULL,
                                  price NUMERIC(15,2) NOT NULL CHECK (price >= 0),
                                  description TEXT,
                                  active BOOLEAN NOT NULL DEFAULT true,
                                  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE consulting_rooms (
                                  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                  medical_center_id UUID NOT NULL,
                                  number INTEGER NOT NULL,
                                  floor INTEGER NOT NULL,
                                  name VARCHAR(50) NOT NULL,
                                  status VARCHAR(50) NOT NULL,
                                  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                                  CONSTRAINT fk_consulting_room_center
                                      FOREIGN KEY (medical_center_id)
                                          REFERENCES medical_centers(id)
                                          ON DELETE CASCADE,
                                          
                                  CONSTRAINT uk_consulting_room_per_center
                                      UNIQUE (medical_center_id, number, floor)
);


