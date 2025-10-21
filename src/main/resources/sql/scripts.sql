CREATE TABLE users (
    username VARCHAR(50) NOT NULL PRIMARY KEY,
    password VARCHAR(500) NOT NULL,
    enabled BOOLEAN NOT NULL
);

CREATE TABLE authorities (
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    CONSTRAINT fk_authorities_users FOREIGN KEY(username) REFERENCES users(username)
);

CREATE UNIQUE INDEX ix_auth_username ON authorities (username, authority);

-- User 1: Plain text password (noop)
INSERT INTO users (username, password, enabled)
VALUES ('user', '{noop}EazyBytes@12345', 1);

INSERT INTO authorities (username, authority)
VALUES ('user', 'READ');

-- User 2: BCrypt encoded password (EazyBytes@54321)
INSERT INTO users (username, password, enabled)
VALUES ('admin', '{bcrypt}$2a$10$QDjP2mL.7bq8h3WqjKcLLe8KepNVRX6cEKm1B9tZSKhD93nOelzTi', 1);

INSERT INTO authorities (username, authority)
VALUES ('admin', 'ADMIN');
