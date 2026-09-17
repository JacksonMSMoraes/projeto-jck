package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.model.Usuario;
import br.csi.projeto_jck.service.UsuarioService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private UsuarioService service;
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/cadastrar")
    public void cadastrar(@RequestBody Usuario usuario) {
        this.service.cadastrar(usuario);
    }

    @PutMapping("/atualizar")
    public void atualizar(@RequestBody Usuario usuario) {
        this.service.atualizar(usuario);
    }

    @DeleteMapping("/{uuid}")
    public void deletar(@PathVariable UUID uuid){
        this.service.deletar(uuid);
    }
}
