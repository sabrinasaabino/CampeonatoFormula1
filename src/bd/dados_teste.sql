USE `automobilismo`;

INSERT INTO `equipe`
    (`codigo`, `descricao`)
VALUES
    (1, 'McLaren'),
    (2, 'Mercedes'),
    (4, 'Ferrari');

INSERT INTO `piloto`
    (`codigo`, `nome`, `numero`, `codigo_equipe`)
VALUES
    (7, 'Charles Leclerc', 16, 4);