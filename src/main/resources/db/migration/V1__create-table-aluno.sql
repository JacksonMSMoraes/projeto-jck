create table aluno(
    id serial not null primary key,
    uuid UUID default gen_random_uuid(),
    nome VARCHAR(50) not null,
    email VARCHAR(100) not null,
    telefone VARCHAR(20) not null,
    datanascimento VARCHAR(11) not null,
    peso NUMERIC(5,2),
    altura NUMERIC(4,2)
)