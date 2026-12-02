-- ============================================================
-- Script de base de datos: Museo de Historia Natural (version basica)
-- Motor: PostgreSQL
-- ============================================================

-- Se eliminan las tablas si ya existen (para poder ejecutar el script varias veces)
-- Primero las tablas que dependen de otras
DROP TABLE IF EXISTS bitacora;
DROP TABLE IF EXISTS compra;
DROP TABLE IF EXISTS exhibicion;
DROP TABLE IF EXISTS usuario;

-- ------------------------------------------------------------
-- Tabla usuario: personas registradas en el portal
-- ------------------------------------------------------------
CREATE TABLE usuario (
    id_usuario SERIAL PRIMARY KEY,              -- identificador autoincremental
    nombre VARCHAR(100) NOT NULL,               -- nombre completo
    correo VARCHAR(120) NOT NULL UNIQUE,        -- correo, no se puede repetir
    clave VARCHAR(100) NOT NULL,                -- clave encriptada (hash)
    rol VARCHAR(20) NOT NULL DEFAULT 'CLIENTE'  -- ADMINISTRADOR, EMPLEADO o CLIENTE
);

-- ------------------------------------------------------------
-- Tabla exhibicion: lo que el museo ofrece para comprar
-- ------------------------------------------------------------
CREATE TABLE exhibicion (
    id_exhibicion SERIAL PRIMARY KEY,           -- identificador autoincremental
    nombre VARCHAR(100) NOT NULL,               -- nombre de la exhibicion
    descripcion VARCHAR(300),                   -- texto corto para la pagina
    precio NUMERIC(8,2) NOT NULL                -- precio por entrada
);

-- ------------------------------------------------------------
-- Tabla compra: cada compra de entradas que hace un cliente
-- ------------------------------------------------------------
CREATE TABLE compra (
    id_compra SERIAL PRIMARY KEY,               -- identificador autoincremental
    id_usuario INT NOT NULL,                    -- cliente que compra
    id_exhibicion INT NOT NULL,                 -- exhibicion que compra
    cantidad INT NOT NULL,                      -- numero de entradas
    fecha_visita DATE NOT NULL,                 -- dia en que visitara el museo
    total NUMERIC(10,2) NOT NULL,               -- precio x cantidad
    fecha_compra TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario),
    FOREIGN KEY (id_exhibicion) REFERENCES exhibicion (id_exhibicion)
);

-- ------------------------------------------------------------
-- Tabla bitacora: registro de lo que pasa en el sistema
-- ------------------------------------------------------------
CREATE TABLE bitacora (
    id_bitacora SERIAL PRIMARY KEY,             -- identificador autoincremental
    id_usuario INT,                             -- usuario que hizo la accion
    accion VARCHAR(150) NOT NULL,               -- ej: REGISTRO, LOGIN, COMPRA
    ip_cliente VARCHAR(45) NOT NULL,            -- IP desde donde se hizo la accion
    fecha_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuario (id_usuario)
);

-- ============================================================
-- Datos iniciales
-- ============================================================

-- Exhibiciones del museo (los precios son de ejemplo)
INSERT INTO exhibicion (nombre, descripcion, precio) VALUES
('Spider Pavilion', 'Pabellon con aranas vivas', 8.00),
('Orcas: Our Shared Future', 'Exhibicion sobre las orcas', 12.00),
('T.REX 3D FILM', 'Pelicula en 3D sobre el Tiranosaurio Rex', 6.00),
('Dinosaur Encounters', 'Experiencia educativa con dinosaurios', 10.00),
('NHM Insider Tour', 'Recorrido guiado por el museo', 15.00);
