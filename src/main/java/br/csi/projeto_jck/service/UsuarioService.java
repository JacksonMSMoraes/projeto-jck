package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.Usuario;
import br.csi.projeto_jck.model.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Usuario usuario) {
        usuario.setUuid(UUID.randomUUID());
        this.repository.save(usuario);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getUsuario(uuid));
    }

    public void atualizar(Usuario usuario) {
        Usuario usuarioAtualizado = getUsuario(usuario.getUuid());
        usuarioAtualizado.setNome(usuario.getNome());
        usuarioAtualizado.setEmail(usuario.getEmail());
        usuarioAtualizado.setSenha(usuario.getSenha());
        this.repository.save(usuarioAtualizado);
    }

    public Usuario getUsuario(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new NoSuchElementException("Usuário não encontrado"));
    }
}
