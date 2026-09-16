package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.Aluno;
import br.csi.projeto_jck.model.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public void salvar(Aluno aluno) {
        aluno.setUuid(UUID.randomUUID());
        this.repository.save(aluno);
    }

    public void deletar(UUID uuid) {
        Aluno aluno = getAluno(uuid);
        this.repository.delete(aluno);
    }

    public void atualizar(Aluno aluno) {
        Aluno alunoAtualizado = getAluno(aluno.getUuid());
        alunoAtualizado.setNome(aluno.getNome());
        alunoAtualizado.setEmail(aluno.getEmail());
        alunoAtualizado.setTelefone(aluno.getTelefone());
        alunoAtualizado.setDataNascimento(aluno.getDataNascimento());
        alunoAtualizado.setPeso(aluno.getPeso());
        alunoAtualizado.setAltura(aluno.getAltura());
        this.repository.save(alunoAtualizado);
    }

    public List<Aluno> listar() {
        return this.repository.findAll();
    }

    public Aluno getAluno(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }
}
