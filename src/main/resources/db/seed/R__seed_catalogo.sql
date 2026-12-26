INSERT INTO anime (titulo, sinopse, ano_lancamento, status, episodios, anilist_id)
VALUES
    ('Cowboy Bebop', 'Caçadores de recompensas viajam pelo sistema solar, fugindo do próprio passado.', 1998, 'FINALIZADO', 26, 1),
    ('Death Note', 'Um estudante encontra um caderno que mata quem tem o nome escrito nele.', 2006, 'FINALIZADO', 37, 1535),
    ('Bocchi the Rock!', 'Uma garota tímida tenta se firmar em uma banda de rock.', 2022, 'FINALIZADO', 12, 130003)
    ON CONFLICT (anilist_id) DO NOTHING;

INSERT INTO manga (titulo, sinopse, ano_lancamento, status, anilist_id)
VALUES
    ('One Piece', 'Um jovem pirata busca o tesouro que dá nome à era dos piratas.', 1997, 'EM_ANDAMENTO', 30013)
    ON CONFLICT (anilist_id) DO NOTHING;