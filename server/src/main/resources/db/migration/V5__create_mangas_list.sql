CREATE TABLE mangas_list
(
    PRIMARY KEY (user_id, manga_id),
    user_id  UUID NOT NULL REFERENCES users (id),
    manga_id UUID NOT NULL REFERENCES mangas (id)
);
