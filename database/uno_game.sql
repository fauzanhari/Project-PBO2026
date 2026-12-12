CREATE DATABASE IF NOT EXISTS uno_game;

USE uno_game;

CREATE TABLE IF NOT EXISTS users (
    id            INT          NOT NULL AUTO_INCREMENT,
    username      VARCHAR(50)  NOT NULL,
    password      VARCHAR(255) NOT NULL,

    PRIMARY KEY (id),
    UNIQUE KEY uq_users_username (username)
);

CREATE TABLE IF NOT EXISTS matches (
    id          INT          NOT NULL AUTO_INCREMENT,
    mode        VARCHAR(50)  NOT NULL,
    played_at   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    winner_name VARCHAR(100) NOT NULL,

    PRIMARY KEY (id),
    INDEX idx_matches_played_at (played_at)
);

--user_id boleh NULL untuk bot atau guest.

CREATE TABLE IF NOT EXISTS match_players (
    id          INT          NOT NULL AUTO_INCREMENT,
    match_id    INT          NOT NULL,
    user_id     INT          NULL,
    player_name VARCHAR(100) NOT NULL,
    score       INT          NOT NULL DEFAULT 0,

    PRIMARY KEY (id),
    CONSTRAINT fk_match_players_match
        FOREIGN KEY (match_id) REFERENCES matches (id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_match_players_user
        FOREIGN KEY (user_id) REFERENCES users (id)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT chk_match_players_score CHECK (score >= 0),

    INDEX idx_match_players_match_id (match_id),
    INDEX idx_match_players_user_id (user_id)
);