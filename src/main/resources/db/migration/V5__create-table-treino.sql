create table treino(
                        id serial NOT NULL PRIMARY KEY,
                        uuid UUID DEFAULT gen_random_uuid(),
                        nome VARCHAR(120) NOT NULL,
                        diasemana VARCHAR(15) NOT NULL,
                        datacriacao VARCHAR(11) NOT NULL
)