package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.model.Usuario;
import br.csi.projeto_jck.service.UsuarioService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
