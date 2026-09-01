package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.Exercicio;
import br.csi.projeto_jck.model.ExercicioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExercicioService {

    private final ExercicioRepository repository;

    public ExercicioService(ExercicioRepository repository) {
        this.repository = repository;
    }

    public void inserir(Exercicio exercicio) {
        this.repository.save(exercicio);
    }

    public void deletar(Long id) {
        this.repository.deleteById(id);
    }

    public void atualizar(Exercicio atualizar) {
        Exercicio exercicio = this.repository.getReferenceById(atualizar.getId());
        exercicio.setNome(atualizar.getNome());
        exercicio.setGrupoMuscular(atualizar.getGrupoMuscular());
        exercicio.setDescricao(atualizar.getDescricao());
        this.repository.save(exercicio);
    }

    public List<Exercicio> listar() {
        return this.repository.findAll();
    }

    public Exercicio getExercicio(Long id) {
        return this.repository.findById(id).get();
    }
}
