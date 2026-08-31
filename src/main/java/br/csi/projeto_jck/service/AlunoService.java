package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.Aluno;
import br.csi.projeto_jck.model.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public void inserir(Aluno aluno) {
        this.repository.save(aluno);
    }

    public void excluir(Long id) {
        this.repository.deleteById(id);
    }

    public void atualizar(Aluno atualizar) {
        Aluno aluno = this.repository.getReferenceById(atualizar.getId());
        aluno.setNome(atualizar.getNome());
        aluno.setEmail(atualizar.getEmail());
        aluno.setTelefone(atualizar.getTelefone());
        aluno.setDataNascimento(atualizar.getDataNascimento());
        aluno.setPeso(atualizar.getPeso());
        aluno.setAltura(atualizar.getAltura());
        this.repository.save(aluno);
    }

    public List<Aluno> listar() {
        return this.repository.findAll();
    }

    public Aluno getAluno(Long id) {
        return this.repository.findById(id).get();
    }
}
