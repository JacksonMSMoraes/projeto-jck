package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.Usuario;
import br.csi.projeto_jck.model.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Usuario usuario) {
        this.repository.save(usuario);
    }

    public void excluir(Long id) {
        this.repository.deleteById(id);
    }

    



}
