-- F1 Manager | Dados da temporada 2026 - amostra de 3 GPs
-- Grid de abertura, resultados finais dos GPs (sem Sprint), 5 melhores
-- voltas por GP e 2 decisoes disciplinares selecionadas. Nao e a temporada inteira.
-- Veiculos: identificadores internos, nao numeros de chassis oficiais.
-- Fontes: https://www.formula1.com/en/results/2026/races
-- https://www.formula1.com/en/results/2026/races/1279/australia/race-result
-- https://www.formula1.com/en/results/2026/races/1280/china/race-result
-- https://www.formula1.com/en/results/2026/races/1281/japan/race-result
-- Para tempos de volta, consultar as mesmas URLs com /fastest-laps.
-- Grid: https://www.formula1.com/en/latest/article/all-the-2026-f1-driver-numbers-confirmed-in-full.5rh7o9mPntG7NerzVk9onc
-- Penalidades: FIA, GP Australia documento 60 e GP China documento 72.
-- Segundos = 0 para stop-and-go: duracao numerica nao registrada no documento.
-- Nao executar duas vezes. Conferir as tabelas antes de iniciar.
-- VERSAO ENTREGA: executar apenas em banco com as nove tabelas vazias.

USE `automobilismo`;

-- BLOCO 1: equipe
INSERT INTO `equipe`
    (`codigo`, `descricao`)
VALUES
    (1, 'McLaren'),
    (2, 'Mercedes'),
    (3, 'Red Bull Racing'),
    (4, 'Ferrari'),
    (5, 'Williams'),
    (6, 'Racing Bulls'),
    (7, 'Aston Martin'),
    (8, 'Haas'),
    (9, 'Audi'),
    (10, 'Alpine'),
    (11, 'Cadillac');

-- BLOCO 2: piloto
INSERT INTO `piloto`
    (`codigo`, `nome`, `numero`, `codigo_equipe`)
VALUES
    (1, 'Lando Norris', 1, 1),
    (2, 'Oscar Piastri', 81, 1),
    (3, 'George Russell', 63, 2),
    (4, 'Kimi Antonelli', 12, 2),
    (5, 'Max Verstappen', 3, 3),
    (6, 'Isack Hadjar', 6, 3),
    (7, 'Charles Leclerc', 16, 4),
    (8, 'Lewis Hamilton', 44, 4),
    (9, 'Carlos Sainz', 55, 5),
    (10, 'Alexander Albon', 23, 5),
    (11, 'Liam Lawson', 30, 6),
    (12, 'Arvid Lindblad', 41, 6),
    (13, 'Fernando Alonso', 14, 7),
    (14, 'Lance Stroll', 18, 7),
    (15, 'Esteban Ocon', 31, 8),
    (16, 'Oliver Bearman', 87, 8),
    (17, 'Gabriel Bortoleto', 5, 9),
    (18, 'Nico Hulkenberg', 27, 9),
    (19, 'Pierre Gasly', 10, 10),
    (20, 'Franco Colapinto', 43, 10),
    (21, 'Sergio Perez', 11, 11),
    (22, 'Valtteri Bottas', 77, 11);

-- BLOCO 3: veiculo
INSERT INTO `veiculo`
    (`codigo`, `identificacao`, `codigo_equipe`)
VALUES
    (1, 'McLaren - Carro 1', 1),
    (2, 'McLaren - Carro 81', 1),
    (3, 'Mercedes - Carro 63', 2),
    (4, 'Mercedes - Carro 12', 2),
    (5, 'Red Bull Racing - Carro 3', 3),
    (6, 'Red Bull Racing - Carro 6', 3),
    (7, 'Ferrari - Carro 16', 4),
    (8, 'Ferrari - Carro 44', 4),
    (9, 'Williams - Carro 55', 5),
    (10, 'Williams - Carro 23', 5),
    (11, 'Racing Bulls - Carro 30', 6),
    (12, 'Racing Bulls - Carro 41', 6),
    (13, 'Aston Martin - Carro 14', 7),
    (14, 'Aston Martin - Carro 18', 7),
    (15, 'Haas - Carro 31', 8),
    (16, 'Haas - Carro 87', 8),
    (17, 'Audi - Carro 5', 9),
    (18, 'Audi - Carro 27', 9),
    (19, 'Alpine - Carro 10', 10),
    (20, 'Alpine - Carro 43', 10),
    (21, 'Cadillac - Carro 11', 11),
    (22, 'Cadillac - Carro 77', 11);

-- BLOCO 4: campeonato
INSERT INTO `campeonato`
    (`codigo`, `descricao`, `temporada`)
VALUES
    (1, 'Formula 1', 2026);

-- BLOCO 5: circuito
INSERT INTO `circuito`
    (`codigo`, `nome`, `pais`)
VALUES
    (1, 'Albert Park', 'Australia'),
    (2, 'Shanghai International Circuit', 'China'),
    (3, 'Suzuka', 'Japao');

-- BLOCO 6: corrida
INSERT INTO `corrida`
    (`codigo`, `etapa`, `data_corrida`, `codigo_campeonato`, `codigo_circuito`)
VALUES
    (1, 1, '2026-03-08', 1, 1),
    (2, 2, '2026-03-15', 1, 2),
    (3, 3, '2026-03-29', 1, 3);

-- BLOCO 7: resultado
INSERT INTO `resultado`
    (`codigo`, `codigo_corrida`, `codigo_piloto`, `codigo_veiculo`, `posicao`, `situacao`)
VALUES
    (1, 1, 3, 3, 1, 'CLASSIFICADO'),
    (2, 1, 4, 4, 2, 'CLASSIFICADO'),
    (3, 1, 7, 7, 3, 'CLASSIFICADO'),
    (4, 1, 8, 8, 4, 'CLASSIFICADO'),
    (5, 1, 1, 1, 5, 'CLASSIFICADO'),
    (6, 1, 5, 5, 6, 'CLASSIFICADO'),
    (7, 1, 16, 16, 7, 'CLASSIFICADO'),
    (8, 1, 12, 12, 8, 'CLASSIFICADO'),
    (9, 1, 17, 17, 9, 'CLASSIFICADO'),
    (10, 1, 19, 19, 10, 'CLASSIFICADO'),
    (11, 1, 15, 15, 11, 'CLASSIFICADO'),
    (12, 1, 10, 10, 12, 'CLASSIFICADO'),
    (13, 1, 11, 11, 13, 'CLASSIFICADO'),
    (14, 1, 20, 20, 14, 'CLASSIFICADO'),
    (15, 1, 9, 9, 15, 'CLASSIFICADO'),
    (16, 1, 21, 21, 16, 'CLASSIFICADO'),
    (17, 1, 13, 13, 0, 'ABANDONO'),
    (18, 1, 22, 22, 0, 'ABANDONO'),
    (19, 1, 6, 6, 0, 'ABANDONO'),
    (20, 1, 2, 2, 0, 'NAO_LARGOU'),
    (21, 1, 18, 18, 0, 'NAO_LARGOU'),
    (22, 1, 14, 14, 0, 'NAO_CLASSIFICADO'),
    (23, 2, 4, 4, 1, 'CLASSIFICADO'),
    (24, 2, 3, 3, 2, 'CLASSIFICADO'),
    (25, 2, 8, 8, 3, 'CLASSIFICADO'),
    (26, 2, 7, 7, 4, 'CLASSIFICADO'),
    (27, 2, 16, 16, 5, 'CLASSIFICADO'),
    (28, 2, 19, 19, 6, 'CLASSIFICADO'),
    (29, 2, 11, 11, 7, 'CLASSIFICADO'),
    (30, 2, 6, 6, 8, 'CLASSIFICADO'),
    (31, 2, 9, 9, 9, 'CLASSIFICADO'),
    (32, 2, 20, 20, 10, 'CLASSIFICADO'),
    (33, 2, 18, 18, 11, 'CLASSIFICADO'),
    (34, 2, 12, 12, 12, 'CLASSIFICADO'),
    (35, 2, 22, 22, 13, 'CLASSIFICADO'),
    (36, 2, 15, 15, 14, 'CLASSIFICADO'),
    (37, 2, 21, 21, 15, 'CLASSIFICADO'),
    (38, 2, 5, 5, 0, 'ABANDONO'),
    (39, 2, 13, 13, 0, 'ABANDONO'),
    (40, 2, 14, 14, 0, 'ABANDONO'),
    (41, 2, 2, 2, 0, 'NAO_LARGOU'),
    (42, 2, 1, 1, 0, 'NAO_LARGOU'),
    (43, 2, 17, 17, 0, 'NAO_LARGOU'),
    (44, 2, 10, 10, 0, 'NAO_LARGOU'),
    (45, 3, 4, 4, 1, 'CLASSIFICADO'),
    (46, 3, 2, 2, 2, 'CLASSIFICADO'),
    (47, 3, 7, 7, 3, 'CLASSIFICADO'),
    (48, 3, 3, 3, 4, 'CLASSIFICADO'),
    (49, 3, 1, 1, 5, 'CLASSIFICADO'),
    (50, 3, 8, 8, 6, 'CLASSIFICADO'),
    (51, 3, 19, 19, 7, 'CLASSIFICADO'),
    (52, 3, 5, 5, 8, 'CLASSIFICADO'),
    (53, 3, 11, 11, 9, 'CLASSIFICADO'),
    (54, 3, 15, 15, 10, 'CLASSIFICADO'),
    (55, 3, 18, 18, 11, 'CLASSIFICADO'),
    (56, 3, 6, 6, 12, 'CLASSIFICADO'),
    (57, 3, 17, 17, 13, 'CLASSIFICADO'),
    (58, 3, 12, 12, 14, 'CLASSIFICADO'),
    (59, 3, 9, 9, 15, 'CLASSIFICADO'),
    (60, 3, 20, 20, 16, 'CLASSIFICADO'),
    (61, 3, 21, 21, 17, 'CLASSIFICADO'),
    (62, 3, 13, 13, 18, 'CLASSIFICADO'),
    (63, 3, 22, 22, 19, 'CLASSIFICADO'),
    (64, 3, 10, 10, 20, 'CLASSIFICADO'),
    (65, 3, 14, 14, 0, 'ABANDONO'),
    (66, 3, 16, 16, 0, 'ABANDONO');

-- BLOCO 8: volta
INSERT INTO `volta`
    (`codigo`, `codigo_resultado`, `numero`, `tempo_ms`)
VALUES
    (1, 6, 43, 82091),
    (2, 5, 53, 82358),
    (3, 2, 57, 82417),
    (4, 4, 55, 82423),
    (5, 3, 38, 82579),
    (6, 23, 52, 95275),
    (7, 24, 56, 95400),
    (8, 36, 55, 95964),
    (9, 26, 56, 96011),
    (10, 25, 55, 96092),
    (11, 45, 49, 92432),
    (12, 48, 53, 92549),
    (13, 47, 53, 92634),
    (14, 50, 48, 92777),
    (15, 46, 49, 92996);

-- BLOCO 9: penalidade
INSERT INTO `penalidade`
    (`codigo`, `codigo_resultado`, `descricao`, `segundos`)
VALUES
    (1, 14, 'Stop-and-go por procedimento de largada (duracao nao informada no documento)', 0),
    (2, 36, 'Colisao com o carro 43', 10);

-- Conferencia
SELECT COUNT(*) AS total_equipe FROM `equipe`;
SELECT COUNT(*) AS total_piloto FROM `piloto`;
SELECT COUNT(*) AS total_veiculo FROM `veiculo`;
SELECT COUNT(*) AS total_campeonato FROM `campeonato`;
SELECT COUNT(*) AS total_circuito FROM `circuito`;
SELECT COUNT(*) AS total_corrida FROM `corrida`;
SELECT COUNT(*) AS total_resultado FROM `resultado`;
SELECT COUNT(*) AS total_volta FROM `volta`;
SELECT COUNT(*) AS total_penalidade FROM `penalidade`;
