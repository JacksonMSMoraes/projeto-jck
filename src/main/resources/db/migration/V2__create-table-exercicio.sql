create table exercicio(
                      id serial not null primary key,
                      uuid UUID default gen_random_uuid(),
                      nome VARCHAR(50) not null,
                      grupomuscular VARCHAR(200) not null,
                      descricao VARCHAR(400)
)