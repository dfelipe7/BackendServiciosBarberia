-- ================================
-- TABLA DE CATEGORÍAS
-- ================================
CREATE TABLE categorias (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombreCategoria VARCHAR(255) NOT NULL
);

-- ================================
-- TABLA DE SERVICIOS
-- ================================
CREATE TABLE servicios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    descripcion TEXT,
    precio DOUBLE NOT NULL,
    tiempo_duracion INT NOT NULL,           -- tiempo en minutos, según tu código
    disponible BOOLEAN DEFAULT TRUE,        -- coincide con Boolean disponible
    imagen VARCHAR(255),                    -- solo el nombre o ruta de imagen
    barberos TEXT,                          -- lista de nombres separados por comas
    idCategoria INT NOT NULL,               -- FK hacia la tabla categorias

    FOREIGN KEY (idCategoria) REFERENCES categorias(id)
);
