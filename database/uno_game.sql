-- Database Project PBO UNO Game
-- Jalankan file ini sekali di MySQL (phpMyAdmin atau MySQL Workbench)

CREATE DATABASE IF NOT EXISTS uno_game;
USE uno_game;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS matches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    bot_count INT NOT NULL,
    played_at DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS match_players (
    id INT AUTO_INCREMENT PRIMARY KEY,
    match_id INT NOT NULL,
    user_id INT NULL,
    player_name VARCHAR(50) NOT NULL,
    score INT NOT NULL DEFAULT 0,
    is_winner BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (match_id) REFERENCES matches(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
