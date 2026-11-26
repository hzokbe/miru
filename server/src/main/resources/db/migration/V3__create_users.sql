CREATE TYPE user_role AS ENUM (
    'ADMIN',
    'USER'
    );

CREATE TABLE users
(
    id            UUID PRIMARY KEY,
    username      VARCHAR(32)  NOT NULL UNIQUE,
    email         VARCHAR(254) NOT NULL UNIQUE,
    password_hash VARCHAR(60)  NOT NULL,
    role          user_role    NOT NULL
);
