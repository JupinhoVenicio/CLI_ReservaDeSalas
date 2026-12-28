CREATE TABLE IF NOT EXISTS salas (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    capacidade INT NOT NULL CHECK (capacidade > 0),
    temprojetor BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS reservas (

id SERIAL PRIMARY KEY,
sala_id INT REFERENCES salas(id) ON DELETE RESTRICT NOT NULL,
data DATE NOT NULL,
horario_inicio TIME NOT NULL,
horario_fim TIME NOT NULL,
CHECK(horario_inicio<horario_fim)



);