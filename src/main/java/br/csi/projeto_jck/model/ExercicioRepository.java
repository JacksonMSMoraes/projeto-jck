package br.csi.projeto_jck.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ExercicioRepository extends JpaRepository<Exercicio, Long> {

    Optional<Exercicio> findByUuid(UUID uuid);

}
