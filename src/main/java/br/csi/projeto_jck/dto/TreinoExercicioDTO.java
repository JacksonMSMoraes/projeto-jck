package br.csi.projeto_jck.dto;

import java.util.UUID;

public record TreinoExercicioDTO(
        UUID treinoUuid,
        UUID exercicioUuid,
        Integer series,
        Integer repeticoes,
        Float carga,
        Integer descanso

) {
}
