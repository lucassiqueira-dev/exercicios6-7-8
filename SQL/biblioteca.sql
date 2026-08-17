CREATE TABLE item (
    id          INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigo      VARCHAR(20)  NOT NULL UNIQUE,
    titulo      VARCHAR(150) NOT NULL,
    tipo        VARCHAR(10)  NOT NULL CHECK (tipo IN ('livro', 'revista')),
    autor       VARCHAR(100),
    edicao      INTEGER,
    disponivel  BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_item_campos_por_tipo CHECK (
        (tipo = 'livro'   AND edicao IS NULL) OR
        (tipo = 'revista' AND autor  IS NULL)
    )
);

CREATE TABLE usuario (
    id           INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome         VARCHAR(100) NOT NULL,
    tipo         VARCHAR(10)  NOT NULL CHECK (tipo IN ('aluno', 'professor')),
    limite_itens INTEGER      NOT NULL CHECK (limite_itens > 0)
);

CREATE TABLE emprestimo (
    id                      INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    item_id                 INTEGER NOT NULL REFERENCES item(id),
    usuario_id              INTEGER NOT NULL REFERENCES usuario(id),
    data_retirada           DATE    NOT NULL DEFAULT CURRENT_DATE,
    data_devolucao_prevista DATE    NOT NULL,
    data_devolucao          DATE,
    valor_multa             NUMERIC(10,2) NOT NULL DEFAULT 0 CHECK (valor_multa >= 0),
    CONSTRAINT chk_emprestimo_datas CHECK (
        data_devolucao IS NULL OR data_devolucao >= data_retirada
    )
);

INSERT INTO item (codigo, titulo, tipo, autor, edicao, disponivel) VALUES
    ('L001', 'Dom Casmurro',               'livro',   'Machado de Assis', NULL, TRUE),
    ('L002', 'O Cortiço',                  'livro',   'Aluísio Azevedo',  NULL, TRUE),
    ('R001', 'Superinteressante',          'revista', NULL, 245, TRUE),
    ('R002', 'National Geographic Brasil', 'revista', NULL, 312, TRUE);

INSERT INTO usuario (nome, tipo, limite_itens) VALUES
    ('João',  'aluno',     3),
    ('Maria', 'professor', 5);

INSERT INTO emprestimo (item_id, usuario_id, data_retirada, data_devolucao_prevista, data_devolucao, valor_multa)
VALUES (
    (SELECT id FROM item WHERE codigo = 'L001'),
    (SELECT id FROM usuario WHERE nome = 'João'),
    DATE '2026-08-05',
    DATE '2026-08-19',
    NULL,
    0
);

INSERT INTO emprestimo (item_id, usuario_id, data_retirada, data_devolucao_prevista, data_devolucao, valor_multa)
VALUES (
    (SELECT id FROM item WHERE codigo = 'R001'),
    (SELECT id FROM usuario WHERE nome = 'Maria'),
    DATE '2026-08-01',
    DATE '2026-08-08',
    DATE '2026-08-07',
    0
);

UPDATE item SET disponivel = FALSE WHERE codigo = 'L001';