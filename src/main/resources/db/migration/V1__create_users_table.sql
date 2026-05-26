CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       clerk_user_id VARCHAR(255) NOT NULL UNIQUE,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       first_name VARCHAR(150),
                       last_name VARCHAR(150),
                       phone VARCHAR(30),
                       status VARCHAR(50) NOT NULL,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP,
                       last_login_at TIMESTAMP
);

CREATE INDEX idx_users_email
    ON users(email);

CREATE INDEX idx_users_clerk_user_id
    ON users(clerk_user_id);