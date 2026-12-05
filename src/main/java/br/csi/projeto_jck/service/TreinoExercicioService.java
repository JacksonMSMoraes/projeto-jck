package br.csi.projeto_jck.service;

import br.csi.projeto_jck.dto.TreinoExercicioDTO;
import br.csi.projeto_jck.model.Exercicio;
import br.csi.projeto_jck.model.ExercicioRepository;
import br.csi.projeto_jck.model.Treino;
import br.csi.projeto_jck.model.TreinoExercicio;
import br.csi.projeto_jck.model.TreinoExercicioRepository;
import br.csi.projeto_jck.model.TreinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class TreinoExercicioService {

    private final TreinoExercicioRepository repository;
    private final TreinoRepository treinoRepository;
    private final ExercicioRepository exercicioRepository;

    public TreinoExercicioService(
            TreinoExercicioRepository repository,
            TreinoRepository treinoRepository,
            ExercicioRepository exercicioRepository) {
        this.repository = repository;
        this.treinoRepository = treinoRepository;
        this.exercicioRepository = exercicioRepository;
    }

    public TreinoExercicio salvar(TreinoExercicioDTO dto) {
        Treino treino = treinoRepository.findByUuid(dto.treinoUuid())
                .orElseThrow(() -> new NoSuchElementException("Treino não encontrado"));
        Exercicio exercicio = exercicioRepository.findByUuid(dto.exercicioUuid())
                .orElseThrow(() -> new NoSuchElementException("Exercício não encontrado"));

        TreinoExercicio treinoExercicio = new TreinoExercicio();

        treinoExercicio.setTreino(treino);
        treinoExercicio.setExercicio(exercicio);
        treinoExercicio.setSeries(dto.series());
        treinoExercicio.setRepeticoes(dto.repeticoes());
        treinoExercicio.setCarga(dto.carga());
        treinoExercicio.setDescanso(dto.descanso());
        return this.repository.save(treinoExercicio);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getTreinoExercicio(uuid));
    }

    public TreinoExercicio atualizar(UUID uuid, TreinoExercicioDTO dto) {
        TreinoExercicio treinoExercicio = getTreinoExercicio(uuid);

        Treino treino = treinoRepository.findByUuid(dto.treinoUuid())
                .orElseThrow(() -> new NoSuchElementException("Treino não enconttrado"));
        Exercicio exercicio = exercicioRepository.findByUuid(dto.exercicioUuid())
                .orElseThrow(() -> new NoSuchElementException("Exercício não encontrado"));

        treinoExercicio.setTreino(treino);
        treinoExercicio.setExercicio(exercicio);
        treinoExercicio.setSeries(dto.series());
        treinoExercicio.setRepeticoes(dto.repeticoes());
        treinoExercicio.setCarga(dto.carga());
        treinoExercicio.setDescanso(dto.descanso());

        return this.repository.save(treinoExercicio);
    }

    public List<TreinoExercicio> listar() {
        return this.repository.findAll();
    }

    public TreinoExercicio getTreinoExercicio(UUID uuid) {
        return this.repository.findByUuid(uuid)
                .orElseThrow(() -> new NoSuchElementException(
                        "Treino e exercício não encontrados"
                ));
    }
}
