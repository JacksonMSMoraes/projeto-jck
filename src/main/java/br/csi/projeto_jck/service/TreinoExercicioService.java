package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.TreinoExercicio;
import br.csi.projeto_jck.model.TreinoExercicioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class TreinoExercicioService {

    private final TreinoExercicioRepository repository;

    public TreinoExercicioService(TreinoExercicioRepository repository) {
        this.repository = repository;
    }

    public void salvar(TreinoExercicio treinoExercicio) {
        this.repository.save(treinoExercicio);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getTreinoExercicio(uuid));
    }

    public void atualizar(TreinoExercicio treinoExercicio) {
        TreinoExercicio treinoExercicioAtualizado =
                getTreinoExercicio(treinoExercicio.getUuid());

        treinoExercicioAtualizado.setTreino(treinoExercicio.getTreino());
        treinoExercicioAtualizado.setExercicio(treinoExercicio.getExercicio());
        treinoExercicioAtualizado.setSeries(treinoExercicio.getSeries());
        treinoExercicioAtualizado.setRepeticoes(treinoExercicio.getRepeticoes());
        treinoExercicioAtualizado.setCarga(treinoExercicio.getCarga());
        treinoExercicioAtualizado.setDescanso(treinoExercicio.getDescanso());

        this.repository.save(treinoExercicioAtualizado);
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
