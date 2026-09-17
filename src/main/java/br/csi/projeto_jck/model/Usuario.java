package br.csi.projeto_jck.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Schema(description = "Entidade que representa um usuário no sistema")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do usuário", example = "edddd513-9ecd-45ac-8387-16256eae723d")
    private UUID uuid;

    @NotBlank
    @Column(nullable = false)
    @Schema(description = "Nome do usuário", example = "Lucas")
    private String nome;

    @NotBlank
    @Email(message = "Email inválido")
    @Column(nullable = false, unique = true)
    @Schema(description = "Email do usuário", example = "lucas@gmail.com")
    private String email;

    @NotBlank
    @Size(min = 0, max = 50)
    @Column(nullable = false)
    @Schema(description = "Senha do usuário", example = "senha@123")
    private String senha;
}
