CREATE DATABASE anime_db;
USE anime_db;

-- Tabla de usuarios
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20)
);

-- Tabla de animes
CREATE TABLE animes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    type VARCHAR(50),
    year INT,
    image VARCHAR(255),
    originalname VARCHAR(255),
    rating VARCHAR(10),
    demography VARCHAR(50),
    genre VARCHAR(100),
    image2 VARCHAR(255),
    image3 VARCHAR(255),
    active TINYINT(1) DEFAULT 1
);

-- Tabla de favoritos (relación muchos a muchos entre users y animes)
CREATE TABLE favorites (
    user_id INT,
    anime_id INT,
    PRIMARY KEY (user_id, anime_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (anime_id) REFERENCES animes(id) ON DELETE CASCADE
);

-- Tabla de videos
CREATE TABLE videos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idanime INT,
    episode INT NOT NULL,
    url TEXT NOT NULL,
    image VARCHAR(255),
    FOREIGN KEY (idanime) REFERENCES animes(id) ON DELETE CASCADE
);