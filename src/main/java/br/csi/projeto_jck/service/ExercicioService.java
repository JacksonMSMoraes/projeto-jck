package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.Exercicio;
import br.csi.projeto_jck.model.ExercicioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class ExercicioService {

    private final ExercicioRepository repository;

    public ExercicioService(ExercicioRepository repository) {
        this.repository = repository;
    }

    public void salvar(Exercicio exercicio) {
        exercicio.setUuid(UUID.randomUUID());
        this.repository.save(exercicio);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getExercicio(uuid));
    }

    public void atualizar(Exercicio exercicio) {
        Exercicio exercicioAtualizado = getExercicio(exercicio.getUuid());
        exercicioAtualizado.setNome(exercicio.getNome());
        exercicioAtualizado.setGrupoMuscular(exercicio.getGrupoMuscular());
        exercicioAtualizado.setEquipamento(exercicio.getEquipamento());
        exercicioAtualizado.setDescricao(exercicio.getDescricao());
        this.repository.save(exercicioAtualizado);
    }

    public List<Exercicio> listar() {
        return this.repository.findAll();
    }

    public Exercicio getExercicio(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new NoSuchElementException("Exercício não encontrado"));
    }
}
