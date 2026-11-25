CREATE TYPE manga_status AS ENUM (
    'DISCONTINUED',
    'FINISHED',
    'NOT_YET_PUBLISHED',
    'ON_HIATUS',
    'PUBLISHING'
    );

CREATE TABLE mangas
(
    id             UUID PRIMARY KEY,
    title          VARCHAR(256) NOT NULL UNIQUE,
    japanese_title VARCHAR(256) UNIQUE,
    synopsis       TEXT,
    score          DECIMAL(4, 2),
    chapters       INTEGER,
    volumes        INTEGER,
    status         manga_status NOT NULL,
    published_from DATE,
    published_to   DATE,
    image_source   VARCHAR(256)
);
