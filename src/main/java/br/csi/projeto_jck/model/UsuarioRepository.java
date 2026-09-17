package br.csi.projeto_jck.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUuid(UUID uuid);

    void deleteByUuid(UUID uuid);
}
