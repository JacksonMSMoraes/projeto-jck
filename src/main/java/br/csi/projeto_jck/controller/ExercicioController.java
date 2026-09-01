package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.model.Exercicio;
import br.csi.projeto_jck.service.ExercicioService;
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
@RequestMapping("/exercicio")
public class ExercicioController {

    private ExercicioService service;
    public ExercicioController(ExercicioService service) {
        this.service = service;
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/inserir
    @PostMapping("/inserir")
    public void inserir(@RequestBody Exercicio exercicio) {
        this.service.inserir(exercicio);
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/listar
    @GetMapping("/listar")
    public List<Exercicio> listar() {
        return this.service.listar();
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/atualizar
    @PutMapping("/atualizar")
    public void atualizar(@RequestBody Exercicio exercicio) {
        this.service.atualizar(exercicio);
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/4
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        this.service.deletar(id);
    }
}
