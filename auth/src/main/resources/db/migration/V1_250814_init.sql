-- User thông tin cơ bản để đăng nhập
-- SET search_path TO auth;

CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       email VARCHAR(255) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       status VARCHAR(20) DEFAULT 'ACTIVE', -- ACTIVE, SUSPENDED
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Quyền hoặc vai trò
CREATE TABLE roles (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(50) UNIQUE NOT NULL -- ADMIN, USER, etc.
);

-- Quan hệ N-N giữa user và role
CREATE TABLE user_roles (
                            user_id BIGINT REFERENCES users(id),
                            role_id BIGINT REFERENCES roles(id),
                            PRIMARY KEY (user_id, role_id)
);

-- Lưu refresh token để logout
CREATE TABLE refresh_tokens (
                                id BIGSERIAL PRIMARY KEY,
                                user_id BIGINT REFERENCES users(id),
                                token VARCHAR(500) NOT NULL,
                                expiry_date TIMESTAMP NOT NULL
);
