package br.csi.projeto_jck.service;

import br.csi.projeto_jck.dto.AlunoDTO;
import br.csi.projeto_jck.model.Aluno;
import br.csi.projeto_jck.model.AlunoRepository;
import br.csi.projeto_jck.model.Usuario;
import br.csi.projeto_jck.model.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class AlunoService {

    private final AlunoRepository repository;
    private final UsuarioRepository usuarioRepository;

    public AlunoService(AlunoRepository repository, UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
    }

    public Aluno salvar(AlunoDTO dto) {
        Usuario usuario = this.usuarioRepository.findByUuid(dto.usuarioUuid())
                .orElseThrow(() -> new NoSuchElementException("Usuário não encontrado"));

        Aluno aluno = new Aluno();

        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        aluno.setTelefone(dto.telefone());
        aluno.setDataNascimento(dto.dataNascimento());
        aluno.setPeso(dto.peso());
        aluno.setAltura(dto.altura());
        aluno.setUsuario(usuario);
        return this.repository.save(aluno);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getAluno(uuid));
    }

    public Aluno atualizar(UUID uuid, AlunoDTO dto) {
        Usuario usuario = this.usuarioRepository.findByUuid(dto.usuarioUuid())
                .orElseThrow(() -> new NoSuchElementException("Usuário não encontrado"));

        Aluno aluno = getAluno(uuid);

        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        aluno.setTelefone(dto.telefone());
        aluno.setDataNascimento(dto.dataNascimento());
        aluno.setPeso(dto.peso());
        aluno.setAltura(dto.altura());
        aluno.setUsuario(usuario);
        return this.repository.save(aluno);
    }

    public List<Aluno> listar() {
        return this.repository.findAll();
    }

    public Aluno getAluno(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new NoSuchElementException("Aluno não encontrado"));
    }
}
