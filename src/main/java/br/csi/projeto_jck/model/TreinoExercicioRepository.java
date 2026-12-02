package br.csi.projeto_jck.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TreinoExercicioRepository extends JpaRepository<TreinoExercicio, Long> {

    Optional<TreinoExercicio> findByUuid(UUID uuid);

}
