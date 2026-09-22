create table treino(
                        id serial NOT NULL PRIMARY KEY,
                        uuid UUID DEFAULT gen_random_uuid(),
                        nome VARCHAR(120) NOT NULL,
                        diasemana VARCHAR(15),
                        datacriacao DATE DEFAULT (CURRENT_DATE)
)