-- Poistetaan taulut oikeassa järjestyksessä riippuvuuksien takia
DROP TABLE IF EXISTS games;
DROP TABLE IF EXISTS genres;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS games_genres;



-- Luodaan games taulu --
CREATE TABLE games (
    game_id BIGSERIAL PRIMARY KEY,
    nimi VARCHAR(100) NOT NULL,
    kehittaja VARCHAR(100) NOT NULL,
    julkaisija VARCHAR(100) NOT NULL,
    julkaisupaiva DATE NOT NULL
);

-- Lisätään rivit taulukkoon --
INSERT INTO games (nimi, kehittaja, julkaisija, julkaisupaiva) VALUES
('PEAK', 'Team PEAK', 'Aggro Crab, Landfall', '2025-06-16'),
('Stardew Valley', 'ConcernedApe', 'ConcernedApe', '2016-02-26'),
('Raft', 'Redbeet Interactive', 'Axolot Games', '2022-06-20'),
('R.E.P.O.', 'semiwork', 'semiwork', '2025-02-26'),
('Little Nightmares', 'Tarsier Studios', 'BANDAI NAMCO Entertainment', '2017-04-28'),
('Little Nightmares II', 'Tarsier Studios', 'BANDAI NAMCO Entertainment', '2021-02-11'),
('Counter-Strike 2', 'Valve', 'Valve', '2012-08-21'),
('Apex Legends™', 'Respawn', 'Electronic Arts', '2020-11-05'),
('Stray', 'BlueTwelve Studio', 'Annapurna Interactive', '2022-07-19'),
('Unpacking', 'Witch Beam', 'Balor Games', '2021-11-02'),
('Portal', 'Valve', 'Valve', '2007-10-10'),
('Portal 2', 'Valve', 'Valve', '2011-04-19'),
('Hello Kitty Island Adventure', 'Sunblink', 'Sunblink', '2025-01-30'),
('Lethal Company', 'Zeekerss', 'Zeekerss', '2023-10-24'),
('The Planet Crafter', 'Miju Games', 'Miju Games', '2024-04-10'),
('The Forest', 'Endnight Games Ltd', 'Endnight Games Ltd', '2018-04-30'),
('Sons Of The Forest', 'Endnight Games Ltd', 'Newnight', '2024-02-22'),
('Valheim', 'Iron Gate AB', 'Coffee Stain Publishing', '2021-02-02');



-- Luodaan genres taulu --
CREATE TABLE genres (
    genre_id BIGSERIAL PRIMARY KEY,
    genre_name VARCHAR(50) NOT NULL
);

-- Lisätään rivit taulukkoon --
INSERT INTO genres (genre_name) VALUES
('Multiplayer'),
('Farming Sim'),
('Survival'),
('Horror'),
('Shooting'),
('Adventure'),
('Singleplayer'),
('Puzzle');



-- Luodaan roles taulu --
CREATE TABLE roles (
    role_id BIGSERIAL PRIMARY KEY,
    role_name VARCHAR(10) NOT NULL
);

-- Lisätään rivit taulukkoon --
INSERT INTO roles (role_name) VALUES
('USER'),
('MODERATOR'),
('ADMIN');



-- Luodaan users taulu --
CREATE TABLE users (
    user_id BIGSERIAL PRIMARY KEY,
    kayttajanimi VARCHAR(25) NOT NULL,
    salasana VARCHAR(255) NOT NULL,
    etunimi VARCHAR(30) NOT NULL,
    sukunimi VARCHAR(50) NOT NULL,
    syntymaaika DATE NOT NULL,
    role_id BIGINT REFERENCES roles(role_id)
);

-- Lisätään rivit taulukkoon --
INSERT INTO users (kayttajanimi, salasana, etunimi, sukunimi, syntymaaika, role_id) VALUES
('admin', '$2a$10$080j4KyO4tw/egbGiOYf1OODOSpbCmzH4Cae0CoSiFHEH9iDrGY3i', 'Matti', 'Meikäläinen', '2000-01-01', 3),
('admin2', '$2a$10$nnLQ3KnBh80elNdWOWhmJ.cOth9ebvOykRMvm7fY4a5GTqjgK2eya', 'Maija', 'Mehiläinen', '1995-05-20', 3),
('moderator', '$2a$10$EaoaUTp22vpxKGEwLCU5NO5661G.FHHgntivxrRoQ8oihWX9A9Cfq', 'Eero', 'Esimerkki', '1998-03-15', 2),
('moderator2', '$2a$10$0DbEr1jlob5jLT.L1vtfYOvJ.tc7jYHnbvPr1WFCm4FACK173cN/y', 'Anna', 'Virtanen', '1992-07-22', 2),
('user', '$2a$10$f/7.03/7hhkqDaleZ4d3P.yVeJQQKguhBBELfDwGF8iu1VI/Yz7/C', 'Jussi', 'Korhonen', '2001-11-05', 1),
('user2', '$2a$10$bPnby6djjh2T85qm83M/yus295OSJUKZyfUymRVtsQbQsMbM9s8ci', 'Liisa', 'Nieminen', '1996-04-30', 1);



-- Luodaan games_genres välitaulu --
CREATE TABLE games_genres (
    game_id BIGINT NOT NULL,
    genre_id BIGINT NOT NULL,
    PRIMARY KEY (game_id, genre_id),
    FOREIGN KEY (game_id) REFERENCES games(game_id),
    FOREIGN KEY (genre_id) REFERENCES genres(genre_id)
);

-- Lisätään rivit taulukkoon --
INSERT INTO games_genres (game_id, genre_id) VALUES
-- PEAK --
(1, 1),
-- Stardew Valley --
(2, 2),
-- Raft --
(3, 3), (3, 1), (3, 6),
-- R.E.P.O. --
(4, 1), (4, 4),
-- Little Nightmares --
(5, 4), (5, 7),
-- Little Nightmares II --
(6, 4), (6, 7),
-- Counter-Strike 2 --
(7, 5),
-- Apex Legends --
(8, 5),
-- Stray --
(9, 6), (9, 7),
-- Unpacking --
(10, 7),
-- Portal --
(11, 8), (11, 7),
-- Portal 2 --
(12, 8), (12, 1),
-- Hello Kitty Island Adventure --
(13, 6),
-- Lethal Company --
(14, 1), (14, 4),
-- The Planet Crafter --
(15, 3), (15, 1), (15, 6),
-- The Forest --
(16, 3), (16, 1), (16, 6),
-- Sons of the Forest --
(17, 3), (17, 1), (17, 6),
-- Valheim --
(18, 3), (18, 1), (18, 6);