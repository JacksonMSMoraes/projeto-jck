package br.csi.projeto_jck.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidade que representa um usuário no sistema")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do usuário", example = "edddd513-9ecd-45ac-8387-16256eae723d")
    private UUID uuid;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 50, message = "Nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false)
    @Schema(description = "Nome do usuário", example = "Lucas")
    private String nome;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    @Column(nullable = false, unique = true)
    @Schema(description = "Email do usuário", example = "lucas@gmail.com")
    private String email;

    @NotBlank(message = "Senha é obrigatória")
    @Size(min = 8, max = 50, message = "A senha deve ter entre 8 e 50 caracteres")
    @Column(nullable = false)
    @Schema(description = "Senha do usuário", example = "senha@123")
    private String senha;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<Aluno> alunos;
}
