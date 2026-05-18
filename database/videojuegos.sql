-- ============================================================
-- GameManager - Script de Base de Datos PostgreSQL
-- Autor: Hugo Rodríguez
-- Descripción: Script de referencia para la creación manual
--              de las tablas del sistema.
--              La aplicación las crea automáticamente al iniciar.
-- ============================================================

-- Tabla de géneros
CREATE TABLE IF NOT EXISTS generos (
    id     SERIAL PRIMARY KEY,
    nombre TEXT    NOT NULL UNIQUE
);

-- Datos iniciales de géneros
INSERT INTO generos (nombre) VALUES
    ('Acción'), ('Aventura'), ('RPG'), ('Estrategia'), ('Simulación'),
    ('Deportes'), ('Carreras'), ('Terror'), ('Plataformas'), ('Puzzle'),
    ('Shooter'), ('Lucha'), ('MMORPG'), ('Indie'), ('Sandbox')
ON CONFLICT (nombre) DO NOTHING;

-- Tabla principal de videojuegos
CREATE TABLE IF NOT EXISTS videojuegos (
    id                SERIAL PRIMARY KEY,
    titulo            TEXT    NOT NULL,
    desarrollador     TEXT    NOT NULL,
    anio_lanzamiento  INTEGER,
    genero_id         INTEGER,
    plataforma        TEXT,
    estado            TEXT    CHECK(estado IN ('Por jugar','En progreso','Completado','Abandonado'))
                              DEFAULT 'Por jugar',
    puntuacion        INTEGER CHECK(puntuacion BETWEEN 0 AND 10),
    horas_jugadas     REAL    DEFAULT 0,
    descripcion       TEXT,
    FOREIGN KEY (genero_id) REFERENCES generos(id)
);

-- Tabla de partidas (sesiones de juego)
CREATE TABLE IF NOT EXISTS partidas (
    id              SERIAL PRIMARY KEY,
    videojuego_id   INTEGER NOT NULL,
    fecha           DATE    NOT NULL,   -- formato yyyy-MM-dd
    duracion_horas  REAL    NOT NULL,
    notas           TEXT,
    FOREIGN KEY (videojuego_id) REFERENCES videojuegos(id) ON DELETE CASCADE
);

-- ============================================================
-- Datos de ejemplo (opcional)
-- ============================================================
INSERT INTO videojuegos
    (titulo, desarrollador, anio_lanzamiento, genero_id, plataforma, estado, puntuacion, horas_jugadas, descripcion)
VALUES
    ('The Witcher 3', 'CD Projekt Red', 2015, 3, 'PC', 'Completado', 10, 120.5,
     'Una obra maestra del RPG de mundo abierto.'),
    ('Dark Souls III', 'FromSoftware', 2016, 1, 'PC', 'En progreso', 9, 45.0,
     'Difícil pero muy satisfactorio.'),
    ('Celeste', 'Maddy Thorson', 2018, 14, 'PC', 'Completado', 9, 18.0,
     'Plataformas increíble con gran narrativa.'),
    ('Stardew Valley', 'ConcernedApe', 2016, 5, 'PC', 'En progreso', 8, 60.0,
     'Muy relajante. Gran simulador de granja.'),
    ('Hollow Knight', 'Team Cherry', 2017, 14, 'PC', 'Por jugar', 0, 0.0,
     'Pendiente de empezar.');
