package br.csi.projeto_jck.dto;

import br.csi.projeto_jck.Enum.UsuarioRole;

public record UsuarioDTO(
        String nome,
        String email,
        String senha,
        UsuarioRole role
) {
}
