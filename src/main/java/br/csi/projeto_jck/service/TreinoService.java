package br.csi.projeto_jck.service;

import br.csi.projeto_jck.dto.TreinoDTO;
import br.csi.projeto_jck.model.Aluno;
import br.csi.projeto_jck.model.AlunoRepository;
import br.csi.projeto_jck.model.Treino;
import br.csi.projeto_jck.model.TreinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class TreinoService {

    private final TreinoRepository repository;
    private final AlunoRepository alunoRepository;

    private TreinoService(TreinoRepository repository, AlunoRepository alunoRepository){
        this.repository = repository;
        this.alunoRepository = alunoRepository;
    }

    public Treino salvar(TreinoDTO dto) {
        Aluno aluno = this.alunoRepository.findByUuid(dto.alunoUuid())
                .orElseThrow(() -> new NoSuchElementException("Aluno não encontrado"));

        Treino treino = new Treino();
        treino.setNome(dto.nome());
        treino.setDataCriacao(dto.dataCriacao());
        treino.setDiaSemana(dto.diaSemana());
        treino.setAluno(aluno);
        return this.repository.save(treino);
    }

    public void deletar(UUID uuid) {
        this.repository.delete(getTreino(uuid));
    }

    public Treino atualizar(UUID uuid, TreinoDTO dto) {
        Aluno aluno = this.alunoRepository.findByUuid(dto.alunoUuid())
                .orElseThrow(() -> new NoSuchElementException("Aluno não encontrado"));

        Treino treino = getTreino(uuid);

        treino.setNome(dto.nome());
        treino.setDataCriacao(dto.dataCriacao());
        treino.setDiaSemana(dto.diaSemana());
        treino.setAluno(aluno);
        return this.repository.save(treino);
    }

    public List<Treino> listar(){
        return this.repository.findAll();
    }

    public Treino getTreino(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow(() -> new NoSuchElementException("Treino não encontrado"));
    }
}
