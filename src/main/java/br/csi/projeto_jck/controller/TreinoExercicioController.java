package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.dto.TreinoExercicioDTO;
import br.csi.projeto_jck.model.TreinoExercicio;
import br.csi.projeto_jck.service.TreinoExercicioService;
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
@RequestMapping("/treinoexercicio")
@Tag(name = "TreinoExercicio", description = "Path relacionado a operações de TreinoExercicio")
public class TreinoExercicioController {

    private final TreinoExercicioService service;

    public TreinoExercicioController(TreinoExercicioService service) {
        this.service = service;
    }

    // Testar -> http://localhost:8080/projeto-jck/treinoexercicio/salvar
    @PostMapping("/salvar")
    @Operation(summary = "Adicionar exercício ao treino",
            description = "Associa um exercício a um treino")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Exercício adicionado ao treino com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = TreinoExercicio.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Treino ou exercício não encontrado", content = @Content)
    })
    public ResponseEntity<TreinoExercicio> salvar(
            @RequestBody @Valid TreinoExercicioDTO dto,
            UriComponentsBuilder uriBuilder) {

        TreinoExercicio treinoExercicio = this.service.salvar(dto);

        URI uri = uriBuilder.path("/treinoexercicio/{uuid}")
                .buildAndExpand(treinoExercicio.getUuid()).toUri();

        return ResponseEntity.created(uri).body(treinoExercicio);
    }

    // Testar -> http://localhost:8080/projeto-jck/treinoexercicio/listar
    @GetMapping("/listar")
    @Operation(summary = "Listar exercícios dos treinos",
            description = "Retorna todas as associações entre treinos e exercícios")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    })
    public List<TreinoExercicio> listar() {
        return this.service.listar();
    }

    // Testar -> http://localhost:8080/projeto-jck/treinoexercicio/atualizar/{uuid}
    @PutMapping("/atualizar/{uuid}")
    @Operation(summary = "Atualizar exercício do treino",
            description = "Atualiza as informações de um exercício associado a um treino")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Associação atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Associação não encontrada", content = @Content)
    })
    public ResponseEntity<TreinoExercicio> atualizar(
            @PathVariable UUID uuid,
            @RequestBody @Valid TreinoExercicioDTO dto) {

        TreinoExercicio treinoExercicio = this.service.atualizar(uuid, dto);
        return ResponseEntity.ok(treinoExercicio);
    }

    // Testar -> http://localhost:8080/projeto-jck/treinoexercicio/{uuid}
    @DeleteMapping("/{uuid}")
    @Operation(summary = "Deletar associação",
            description = "Remove um exercício de um treino pelo UUID")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Associação deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Associação não encontrada", content = @Content)
    })
    public ResponseEntity<Void> deletar(@PathVariable UUID uuid) {
        this.service.deletar(uuid);
        return ResponseEntity.noContent().build();
    }
}
