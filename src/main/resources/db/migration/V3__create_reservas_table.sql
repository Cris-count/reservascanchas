-- Tabla de reservas (relaciona usuarios con canchas)
CREATE TABLE IF NOT EXISTS reserva (
    id BIGSERIAL PRIMARY KEY,
    cancha_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    fecha DATE NOT NULL,
    hora TIME NOT NULL,
    CONSTRAINT fk_reserva_cancha FOREIGN KEY (cancha_id) REFERENCES cancha(id) ON DELETE CASCADE,
    CONSTRAINT fk_reserva_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_reserva_user_id ON reserva(user_id);
CREATE INDEX idx_reserva_cancha_id ON reserva(cancha_id);
CREATE INDEX idx_reserva_fecha ON reserva(fecha);
