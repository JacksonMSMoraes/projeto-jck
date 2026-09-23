package br.csi.projeto_jck.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TreinoRepository extends JpaRepository<Treino, Long> {

    Optional<Treino> findByUuid(UUID uuid);

}
