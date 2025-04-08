--- Anime ---
-- ObtenerAnimes

DELIMITER //

CREATE PROCEDURE ObtenerAnimes()
BEGIN
    SELECT * FROM animes;
END //

DELIMITER ;

-- ObtenerAnimesPorId

DELIMITER //

CREATE PROCEDURE ObtenerAnimePorId(IN p_id INT)
BEGIN
    SELECT * FROM animes WHERE id = p_id;
END //

DELIMITER ;

-- InsertarAnimes

DELIMITER //

CREATE PROCEDURE InsertarAnime(
    IN p_name VARCHAR(255),
    IN p_description TEXT,
    IN p_type VARCHAR(50),
    IN p_year INT,
    IN p_image VARCHAR(255),
    IN p_originalname VARCHAR(255),
    IN p_rating VARCHAR(50),
    IN p_demography VARCHAR(50),
    IN p_genre VARCHAR(255),
    IN p_image2 VARCHAR(255),
    IN p_image3 VARCHAR(255),
    IN p_active BOOLEAN
)
BEGIN
    INSERT INTO animes (name, description, type, year, image, originalname, rating, demography, genre, image2, image3, active)
    VALUES (p_name, p_description, p_type, p_year, p_image, p_originalname, p_rating, p_demography, p_genre, p_image2, p_image3, p_active);
END //

DELIMITER ;

-- ActualizarAnimes

DELIMITER //

CREATE PROCEDURE ActualizarAnime(
    IN p_id INT,
    IN p_name VARCHAR(255),
    IN p_description TEXT,
    IN p_type VARCHAR(50),
    IN p_year INT,
    IN p_image VARCHAR(255),
    IN p_originalname VARCHAR(255),
    IN p_rating VARCHAR(50),
    IN p_demography VARCHAR(50),
    IN p_genre VARCHAR(255),
    IN p_image2 VARCHAR(255),
    IN p_image3 VARCHAR(255),
    IN p_active BOOLEAN
)
BEGIN
    UPDATE animes
    SET name = p_name,
        description = p_description,
        type = p_type,
        year = p_year,
        image = p_image,
        originalname = p_originalname,
        rating = p_rating,
        demography = p_demography,
        genre = p_genre,
        image2 = p_image2,
        image3 = p_image3,
        active = p_active
    WHERE id = p_id;
END //

DELIMITER ;

-- EliminarAnimes

DELIMITER //

CREATE PROCEDURE EliminarAnime(IN p_id INT)
BEGIN
    DELETE FROM animes WHERE id = p_id;
END //

DELIMITER ;

--- Usuarios ---
-- ObtenerUsuarios

DELIMITER //

CREATE PROCEDURE ObtenerUsuarios()
BEGIN
    SELECT * FROM users;
END //

DELIMITER ;

-- ObtenerUsuarioPorId

DELIMITER //

CREATE PROCEDURE ObtenerUsuarioPorId(IN p_id INT)
BEGIN
    SELECT * FROM users WHERE id = p_id;
END //

DELIMITER ;

-- GuardarUsuario

DELIMITER //

CREATE PROCEDURE GuardarUsuario(
    IN p_id INT,
    IN p_name VARCHAR(255),
    IN p_email VARCHAR(255),
    IN p_password VARCHAR(255),
    IN p_phone VARCHAR(50)
)
BEGIN
    IF p_id IS NULL THEN
        INSERT INTO users (name, email, password, phone) 
        VALUES (p_name, p_email, p_password, p_phone);
    ELSE
        UPDATE users 
        SET name = p_name, email = p_email, password = p_password, phone = p_phone 
        WHERE id = p_id;
    END IF;
END //

DELIMITER ;

-- EliminarUsuario

DELIMITER //

CREATE PROCEDURE EliminarUsuario(IN p_id INT)
BEGIN
    DELETE FROM users WHERE id = p_id;
END //

DELIMITER ;

-- ObtenerUsuarioPorEmailYPassword

DELIMITER //

CREATE PROCEDURE ObtenerUsuarioPorEmailYPassword(IN p_email VARCHAR(255), IN p_password VARCHAR(255))
BEGIN
    SELECT * FROM users WHERE email = p_email AND password = p_password;
END //

DELIMITER ;

-- BuscarUsuariosPorPatron

DELIMITER //

CREATE PROCEDURE BuscarUsuariosPorPatron(IN p_text VARCHAR(255))
BEGIN
    SELECT * FROM users WHERE name LIKE CONCAT('%', p_text, '%') OR email LIKE CONCAT('%', p_text, '%');
END //

DELIMITER ;

--- Favoritos ---
-- GetUserFavorites

DELIMITER //
CREATE PROCEDURE GetUserFavorites(IN userId INT)
BEGIN
    SELECT * FROM favorites WHERE user_id = userId;
END //
DELIMITER ;

-- AddFavorite

DELIMITER //
CREATE PROCEDURE AddFavorite(IN userId INT, IN animeId INT)
BEGIN
    INSERT INTO favorites (user_id, anime_id) VALUES (userId, animeId);
END //
DELIMITER ;

-- RemoveFavorite

DELIMITER //
CREATE PROCEDURE RemoveFavorite(IN userId INT, IN animeId INT)
BEGIN
    DELETE FROM favorites WHERE user_id = userId AND anime_id = animeId;
END //
DELIMITER ;