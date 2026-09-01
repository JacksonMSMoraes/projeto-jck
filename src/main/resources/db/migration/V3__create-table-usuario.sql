create table usuario(
                      id serial not null primary key,
                      uuid UUID default gen_random_uuid(),
                      nome VARCHAR(50) not null,
                      email VARCHAR(150) not null,
                      senha VARCHAR(255) not null,
)