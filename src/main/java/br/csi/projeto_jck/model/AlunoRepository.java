package br.csi.projeto_jck.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    Optional<Aluno> findByUuid(UUID uuid);

}
