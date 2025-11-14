
CREATE DATABASE IF NOT EXISTS space_images CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE space_images;

DROP TABLE IF EXISTS space_image;
CREATE TABLE space_image (
  id INT AUTO_INCREMENT PRIMARY KEY,
  codigoRegistro VARCHAR(50) NOT NULL UNIQUE,
  titulo VARCHAR(255),
  fecha DATE,
  explicacion TEXT,
  urlImagen VARCHAR(1024),
  urlHD VARCHAR(1024),
  mediaType VARCHAR(50),
  copyright VARCHAR(255),
  nombreAstronomo VARCHAR(120),
  emailAstronomo VARCHAR(120),
  categoria VARCHAR(60),
  calificacion INT,
  comentarios TEXT,
  favorito BOOLEAN,
  fechaDescarga DATE,
  fechaRegistro DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- INSERT sample (optional)
-- INSERT INTO space_image (codigoRegistro, titulo) VALUES ('APOD-20250101','Sample');
