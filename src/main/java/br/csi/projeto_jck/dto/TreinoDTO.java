package br.csi.projeto_jck.dto;

import java.util.UUID;

public record TreinoDTO(
        String nome,
        String dataCriacao,
        String diaSemana,
        UUID alunoUuid
) {
}
