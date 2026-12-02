# JCK

Sistema de gerenciamento de treinos para personal trainers, desenvolvido como projeto de faculdade. Permite que um usuário (personal) cadastre seus alunos, monte treinos personalizados e organize um catálogo reutilizável de exercícios.

##  Funcionalidades

- Cadastro e gerenciamento de alunos
- Catálogo de exercícios (grupo muscular, equipamento, descrição)
- Criação de treinos vinculados a um aluno
- Prescrição de exercícios dentro do treino (séries, repetições, carga, descanso, ordem)
- Organização dos treinos por dia da semana

##  Tecnologias

- **Java + Spring Boot**
- **PostgreSQL** como banco de dados
- **Spring Data JPA** para persistência

##  Estrutura do projeto

```
src/main/java/br/csi/projeto_jck
├── controller      # Endpoints da API
├── model           # Entidades JPA
├── service         # Regras de negócio
├── docs            # Documentos
└── infro           # (infraestrutura)
```

##  Modelo de Dados (ER)
Notas:
   1. Este diagrama é uma versão preliminar e ainda está sujeito a alterações conforme o desenvolvimento avança.
   2. PDF do diagrama na pasta docs.

```mermaid
erDiagram
    USUARIO ||--o{ ALUNO : gerencia
    ALUNO ||--o{ TREINO : possui
    TREINO ||--o{ TREINOEXERCICIO : contem
    EXERCICIO ||--o{ TREINOEXERCICIO : usado_em

    USUARIO {
        int id PK
        uuid uuid
        string nome
        string email
        string senha
    }
    ALUNO {
        int id PK
        uuid uuid
        int usuario_id FK
        string nome
        string email
        string telefone
        string datanascimento
        float peso
        float altura
    }
    TREINO {
        int id PK
        uuid uuid
        int aluno_id FK
        int usuario_id FK
        string nome
        string datacriacao
        string diasemana
    }
    EXERCICIO {
        int id PK
        uuid uuid
        string nome
        string grupomuscular
        string descricao
        string equipamento
    }
    TREINOEXERCICIO {
        int id PK
        uuid uuid
        int treino_id FK
        int exercicio_id FK
        int series
        int repeticoes
        float carga
        int descanso
    }
```

##  Modelo de Dados (UML)
Notas:
   1. Este diagrama é uma versão preliminar e ainda está sujeito a alterações conforme o desenvolvimento avança.
   2. PDF do diagrama na pasta docs.

```mermaid
classDiagram
    class Usuario {
        -Long id
        -UUID uuid
        -String nome
        -String email
        -String senha
        +cadastrar(Usuario) void
        +deletar(UUID) void
        +atualizar(Usuario) void
        +getUsuario(UUID) Usuario
    }
 
    class Aluno {
        -Long id
        -UUID uuid
        -String nome
        -String email
        -String telefone
        -String dataNascimento
        -Float peso
        -Float altura
        +salvar(Aluno) void
        +deletar(UUID) void
        +atualizar(Aluno) void
        +listar() List Aluno
        +getAluno(UUID) Aluno
    }
 
    class Treino {
        -Long id
        -UUID uuid
        -String nome
        -String dataCriacao
        -String diaSemana
        +salvar(Treino) void
        +deletar(UUID) void
        +atualizar(Treino) void
        +listar() List Treino
        +getTreino(UUID) Treino
    }
 
    class Exercicio {
        -Long id
        -UUID uuid
        -String nome
        -String grupoMuscular
        -String descricao
        -String equipamento
        +salvar(Exercicio) void
        +deletar(UUID) void
        +atualizar(Exercicio) void
        +listar() List Exercicio
        +getExercicio(UUID) Exercicio
    }
 
    class TreinoExercicio {
        -Long id
        -UUID uuid
        -Long treino_id
        -Long exercicio_id
        -int series
        -int repeticoes
        -Float carga
        -int descanso
    }
 
    Usuario "1" --> "*" Aluno : gerencia
    Aluno "1" --> "*" Treino : possui
    Treino "1" --> "*" TreinoExercicio : contem
    Exercicio "1" --> "*" TreinoExercicio : usado_em
```

##  Como rodar o projeto

### Pré-requisitos
- Java 17+
- Maven
- PostgreSQL rodando localmente (ou via Docker)

### Passos

1. Clone o repositório
   ```bash
   git clone https://github.com/seu-usuario/projeto-jck.git
   cd projeto-jck
   ```

2. Configure o banco de dados em `src/main/resources/application.properties`
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/jckdb
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha
   spring.jpa.hibernate.ddl-auto=update
   ```

3. Crie o banco no PostgreSQL
   ```sql
   CREATE DATABASE jckdb;
   ```

4. Rode a aplicação
   ```bash
   ./mvnw spring-boot:run
   ```

A API sobe por padrão em `http://localhost:8080`.

##  Status

Projeto em desenvolvimento, feito para fins acadêmicos.
