ALTER TABLE aluno ADD COLUMN usuario_id INTEGER,
ADD CONSTRAINT fk_aluno_usuario
FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE SET NULL;