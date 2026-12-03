ALTER TABLE treinoexercicio
ADD CONSTRAINT uk_treino_exercicio
UNIQUE (treino_id, exercicio_id);