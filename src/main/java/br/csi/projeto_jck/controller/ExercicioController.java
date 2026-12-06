package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.dto.ExercicioDTO;
import br.csi.projeto_jck.model.Exercicio;
import br.csi.projeto_jck.model.Treino;
import br.csi.projeto_jck.service.ExercicioService;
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
@RequestMapping("/exercicio")
@Tag(name = "Exercício", description = "Path relacionado a operações de Exercício")
public class ExercicioController {

    private final ExercicioService service;
    public ExercicioController(ExercicioService service) {
        this.service = service;
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/salvar
    @PostMapping("/salvar")
    @Operation(summary = "Criar um novo exercício", description = "Cria um novo exercício e o adiciona à lista")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Exercício criado com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Exercicio.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content)
    })
    public ResponseEntity<Exercicio> salvar(
            @RequestBody @Valid ExercicioDTO dto,
            UriComponentsBuilder uriBuilder) {

        Exercicio exercicio = this.service.salvar(dto);
        URI uri = uriBuilder.path("/exercicio/{uuid}").buildAndExpand(exercicio.getUuid()).toUri();
        return ResponseEntity.created(uri).body(exercicio);
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/listar
    @GetMapping("/listar")
    @Operation(summary = "Listar todos exercício", description = "Retorna a lista completa de exercícios cadastrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    })
    public List<Exercicio> listar() {
        return this.service.listar();
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/atualizar/{uuid}
    @PutMapping("/atualizar/{uuid}")
    @Operation(summary = "Atualizar um exercício", description = "Atualiza um exercício existente")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Exercício atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Exercício não encontrado", content = @Content)
    })
    public ResponseEntity<Exercicio> atualizar(
            @PathVariable UUID uuid,
            @RequestBody @Valid ExercicioDTO dto) {

        Exercicio exercicio = this.service.atualizar(uuid, dto);
        return ResponseEntity.ok(exercicio);
    }

    //Testar -> http://localhost:8080/projeto-jck/exercicio/{uuid}
    @DeleteMapping("/{uuid}")
    @Operation(summary = "Deletar um exercício", description = "Remove um exercício cadastrado pelo UUID")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Exercício deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Exercício não encontrado", content = @Content)
    })
    public ResponseEntity<Treino> deletar(@PathVariable UUID uuid) {
        this.service.deletar(uuid);
        return ResponseEntity.noContent().build();
    }
}
