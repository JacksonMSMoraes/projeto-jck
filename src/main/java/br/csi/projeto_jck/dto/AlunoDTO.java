package br.csi.projeto_jck.dto;

import java.util.UUID;

public record AlunoDTO(
        String nome,
        String email,
        String telefone,
        String dataNascimento,
        Float peso,
        Float altura,
        UUID usuarioUuid
) {
}
