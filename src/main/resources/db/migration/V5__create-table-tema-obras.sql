CREATE TABLE anime_tema (
    anime_id BIGINT NOT NULL,
    tema_id BIGINT NOT NULL,

    PRIMARY KEY (anime_id, tema_id),

    FOREIGN KEY (anime_id) REFERENCES anime(id),
    FOREIGN KEY (tema_id) REFERENCES tema(id)
);

CREATE TABLE manga_tema (
    manga_id BIGINT NOT NULL,
    tema_id BIGINT NOT NULL,

    PRIMARY KEY (manga_id, tema_id),

    FOREIGN KEY (manga_id) REFERENCES manga(id),
    FOREIGN KEY (tema_id) REFERENCES tema(id)
);