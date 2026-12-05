package br.csi.projeto_jck.service;

import br.csi.projeto_jck.dto.ExercicioDTO;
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

    public Exercicio salvar(ExercicioDTO dto) {
        Exercicio exercicio = new Exercicio();

        exercicio.setUuid(UUID.randomUUID());
        exercicio.setNome(dto.nome());
        exercicio.setGrupoMuscular(dto.grupoMuscular());
        exercicio.setEquipamento(dto.equipamento());
        exercicio.setDescricao(dto.descricao());
        return this.repository.save(exercicio);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getExercicio(uuid));
    }

    public Exercicio atualizar(UUID uuid, ExercicioDTO dto) {
        Exercicio exercicio = getExercicio(uuid);

        exercicio.setNome(dto.nome());
        exercicio.setGrupoMuscular(dto.grupoMuscular());
        exercicio.setEquipamento(dto.equipamento());
        exercicio.setDescricao(dto.descricao());
        return this.repository.save(exercicio);
    }

    public List<Exercicio> listar() {
        return this.repository.findAll();
    }

    public Exercicio getExercicio(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new NoSuchElementException("Exercício não encontrado"));
    }
}
