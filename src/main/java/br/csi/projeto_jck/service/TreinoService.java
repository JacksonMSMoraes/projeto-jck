package br.csi.projeto_jck.service;

import br.csi.projeto_jck.model.Treino;
import br.csi.projeto_jck.model.TreinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class TreinoService {

    private final TreinoRepository repository;

    private TreinoService(TreinoRepository repository){
        this.repository = repository;
    }

    public void salvar(Treino treino) {
        treino.setUuid(UUID.randomUUID());
        this.repository.save(treino);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getTreino(uuid));
    }

    public void atualizar(Treino treino) {
        Treino treinoAtualizado = getTreino(treino.getUuid());
        treinoAtualizado.setNome(treino.getNome());
        treinoAtualizado.setDataCriacao(treino.getDataCriacao());
        treinoAtualizado.setDiaSemana(treino.getDiaSemana());
        this.repository.save(treinoAtualizado);
    }

    public List<Treino> listar(){
        return this.repository.findAll();
    }

    public Treino getTreino(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new NoSuchElementException("Treino não encontrado"));
    }
}
