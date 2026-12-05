package br.csi.projeto_jck.controller;

import br.csi.projeto_jck.dto.AlunoDTO;
import br.csi.projeto_jck.model.Aluno;
import br.csi.projeto_jck.model.Treino;
import br.csi.projeto_jck.service.AlunoService;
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
@RequestMapping("/aluno")
@Tag(name = "Aluno", description = "Path relacionado a operações de aluno")
public class AlunoController {

    private final AlunoService service;
    public AlunoController(AlunoService service) {
        this.service = service;
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/salvar
    @PostMapping("/salvar")
    @Operation(summary = "Criar um novo aluno", description = "Cria um novo aluno e o adiciona à lista")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Aluno criado com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Aluno.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content)
    })
    public ResponseEntity<Aluno> salvar(@RequestBody @Valid AlunoDTO dto, UriComponentsBuilder uriBuilder) {
        Aluno aluno = this.service.salvar(dto);
        URI uri = uriBuilder.path("/aluno/{uuid}").buildAndExpand(aluno.getUuid()).toUri();
        return ResponseEntity.created(uri).body(aluno);
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/listar
    @GetMapping("/listar")
    @Operation(summary = "Listar todos aluno", description = "Retorna a lista completa de alunos cadastrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    })
    public List<Aluno> listar() {
        return this.service.listar();
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/atualizar/{uuid}
    @PutMapping("/atualizar/{uuid}")
    @Operation(summary = "Atualizar um aluno", description = "Atualiza um aluno existente")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Aluno atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado", content = @Content)
    })
    public ResponseEntity<Aluno> atualizar(@PathVariable UUID uuid, @RequestBody @Valid AlunoDTO dto) {
        Aluno aluno = this.service.atualizar(uuid, dto);
        return ResponseEntity.ok(aluno);
    }

    //Testar -> http://localhost:8080/projeto-jck/aluno/{uuid}
    @DeleteMapping("/{uuid}")
    @Operation(summary = "Deletar um aluno", description = "Remove um aluno cadastrado pelo UUID")
    @Transactional
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Aluno deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado", content = @Content)
    })
    public ResponseEntity<Treino> deletar(@PathVariable UUID uuid) {
        this.service.deletar(uuid);
        return ResponseEntity.noContent().build();
    }
}
