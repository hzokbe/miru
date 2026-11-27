CREATE TABLE favorite_animes_list
(
    PRIMARY KEY (user_id, anime_id),
    user_id  UUID NOT NULL REFERENCES users (id),
    anime_id UUID NOT NULL REFERENCES animes (id)
);
