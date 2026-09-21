package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.model.Usuario;
import br.csi.projeto_jck.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/usuario")
@Tag(name = "Usuário", description = "Path relacionado a operações de usuário")
public class UsuarioController {

    private UsuarioService service;
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    //Testar -> http://localhost:8080/projeto-jck/usuario/cadastrar
    @PostMapping("/cadastrar")
    @Operation(summary = "Cadastrar um novo usuário", description = "Cadastro de um novo usuário")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuário cadastrado com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Usuario.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content)
    })
    public ResponseEntity cadastrar(@RequestBody @Valid Usuario usuario, UriComponentsBuilder uriBuilder) {
        this.service.cadastrar(usuario);
        URI uri = uriBuilder.path("/usuario/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(usuario);
    }

    //Testar -> http://localhost:8080/projeto-jck/usuario/atualizar
    @PutMapping("/atualizar")
    @Operation(summary = "Atualizar um usuário", description = "Atualiza um usuário existente")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content)
    })
    public ResponseEntity atualizar(@RequestBody @Valid Usuario usuario) {
        this.service.atualizar(usuario);
        return ResponseEntity.ok(usuario);
    }

    //Testar -> http://localhost:8080/projeto-jck/usuario/{uuid}
    @DeleteMapping("/{uuid}")
    @Operation(summary = "Deletar um usuário", description = "Remove um usuário cadastrado pelo UUID")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Usuário deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content)
    })
    public ResponseEntity deletar(@PathVariable UUID uuid){
        this.service.deletar(uuid);
        return ResponseEntity.noContent().build();
    }
}
