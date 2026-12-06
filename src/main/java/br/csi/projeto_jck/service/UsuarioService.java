package br.csi.projeto_jck.service;

import br.csi.projeto_jck.dto.UsuarioDTO;
import br.csi.projeto_jck.model.Usuario;
import br.csi.projeto_jck.model.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario cadastrar(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(new BCryptPasswordEncoder().encode(dto.senha()));
        usuario.setRole(dto.role());
        return this.repository.save(usuario);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getUsuario(uuid));
    }

    public Usuario atualizar(UUID uuid, UsuarioDTO dto) {
        Usuario usuario = getUsuario(uuid);

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());
        usuario.setRole(dto.role());
        return this.repository.save(usuario);
    }

    public Usuario getUsuario(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new NoSuchElementException("Usuário não encontrado"));
    }
}
