CREATE TABLE treinoexercicio (
    id SERIAL PRIMARY KEY,
    treino_id INTEGER NOT NULL,
    exercicio_id INTEGER NOT NULL,
    series INTEGER NOT NULL,
    repeticoes INTEGER NOT NULL,
    carga NUMERIC(4,2) NOT NULL,
    descanso INTEGER NOT NULL,

    CONSTRAINT fk_treino
    FOREIGN KEY (treino_id)
    REFERENCES treino(id),

    CONSTRAINT fk_exercicio
    FOREIGN KEY (exercicio_id)
    REFERENCES exercicio(id)
);