package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.model.Aluno;
import br.csi.projeto_jck.service.AlunoService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private AlunoService service;
    public AlunoController(AlunoService service) {
        this.service = service;
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/inserir
    @PostMapping("/inserir")
    public void inserir(@RequestBody Aluno aluno) {
        this.service.inserir(aluno);
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/listar
    @GetMapping("/listar")
    public List<Aluno> listar() {
        return this.service.listar();
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/atualizar
    @PutMapping("/atualizar")
    public void atualizar(@RequestBody Aluno aluno) {
        this.service.atualizar(aluno);
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/1
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        this.service.deletar(id);
    }
}
