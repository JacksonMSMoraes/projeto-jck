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
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Schema(description = "Entidade que representa um aluno no sistema")
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do aluno", example = "edddd513-9ecd-45ac-8387-16256eae723a")
    private UUID uuid;

    @NotBlank
    @Column(nullable = false)
    @Schema(description = "Nome do aluno", example = "Maria")
    private String nome;

    @NotBlank
    @Email(message = "Email inválido")
    @Column(nullable = false, unique = true)
    @Schema(description = "Email do aluno", example = "maria@gmail.com")
    private String email;

    @NotBlank
    @Column(nullable = false)
    @Schema(description = "Telefone do aluno", example = "(99)99999-9999")
    private String telefone;

    @NotBlank
    @Column(name = "datanascimento", nullable = false)
    @Schema(description = "Data de nascimento do aluno", example = "01/01/2000")
    private String dataNascimento;

    @NotBlank
    @Column(nullable = false)
    @Schema(description = "Peso do aluno", example = "80.0")
    private Float peso;

    @NotBlank
    @Column(nullable = false)
    @Schema(description = "Atura do aluno", example = "1.80")
    private Float altura;
}
