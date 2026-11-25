CREATE TYPE anime_status AS ENUM (
    'CURRENTLY_AIRING',
    'FINISHED_AIRING',
    'NOT_YET_AIRED'
    );

CREATE TYPE anime_type AS ENUM (
    'CM',
    'MOVIE',
    'MUSIC',
    'ONA',
    'OVA',
    'PV',
    'SPECIAL',
    'TV',
    'TV_SPECIAL'
    );

CREATE TABLE animes
(
    id             UUID PRIMARY KEY,
    title          VARCHAR(256) NOT NULL UNIQUE,
    japanese_title VARCHAR(256) UNIQUE,
    synopsis       TEXT,
    score          DECIMAL(4, 2),
    type           anime_type   NOT NULL,
    episodes       INTEGER,
    status         anime_status NOT NULL,
    aired_from     DATE,
    aired_to       DATE,
    image_source   VARCHAR(256)
);
