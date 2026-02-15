-- Tabla de canchas disponibles para reserva
CREATE TABLE IF NOT EXISTS cancha (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    tipo VARCHAR(100),
    disponible BOOLEAN NOT NULL DEFAULT true
);
