package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.model.Treino;
import br.csi.projeto_jck.service.TreinoService;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/treino")
@Tag(name = "Treino", description = "Path relacionado a operações de treino")
public class TreinoController {

    private final TreinoService service;
    public TreinoController(TreinoService service) {
        this.service = service;
    }

    //Testar -> http://localhost:8080/projeto-jck/treino/salvar
    @PostMapping("/salvar")
    @Operation(summary = "Criar um novo treino", description = "Cria um novo treino e o adiciona à lista")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Treino criado com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Treino.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content)
    })
    public ResponseEntity salvar(@RequestBody @Valid Treino treino, UriComponentsBuilder uriBuilder) {
        this.service.salvar(treino);
        URI uri = uriBuilder.path("/treino/{id}").buildAndExpand(treino.getId()).toUri();
        return ResponseEntity.created(uri).body(treino);
    }

    //Testar -> http://localhost:8080/projeto-jck/treino/listar
    @GetMapping("/listar")
    @Operation(summary = "Listar todos treinos", description = "Retorna a lista completa de treinos cadastrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    })
    public List<Treino> listar() {
        return this.service.listar();
    }

    //Testar -> http://localhost:8080/projeto-jck/treino/atualizar
    @PutMapping("/atualizar")
    @Operation(summary = "Atualizar um treino", description = "Atualiza um treino existente")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Treino atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Treino não encontrado", content = @Content)
    })
    public ResponseEntity atualizar(@RequestBody @Valid Treino treino) {
        this.service.atualizar(treino);
        return ResponseEntity.ok(treino);
    }

    //Testar -> http://localhost:8080/projeto-jck/treino/{uuid}
    @DeleteMapping("/{uuid}")
    @Operation(summary = "Deletar um treino", description = "Remove um treino cadastrado pelo UUID")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Treino deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Treino não encontrado", content = @Content)
    })
    public ResponseEntity deletar(@PathVariable UUID uuid) {
        this.service.deletar(uuid);
        return ResponseEntity.noContent().build();
    }
}
