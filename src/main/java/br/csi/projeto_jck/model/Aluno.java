package br.csi.projeto_jck.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "aluno")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidade que representa um aluno no sistema")
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do aluno", example = "edddd513-9ecd-45ac-8387-16256eae723a")
    private UUID uuid;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 50, message = "Nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false)
    @Schema(description = "Nome do aluno", example = "Maria")
    private String nome;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    @Column(nullable = false, unique = true)
    @Schema(description = "Email do aluno", example = "maria@gmail.com")
    private String email;

    @NotBlank(message = "Telefone é obrigatório")
    @Pattern(
            regexp = "\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}",
            message = "Telefone inválido"
    )
    @Column(nullable = false)
    @Schema(description = "Telefone do aluno", example = "(99)99999-9999")
    private String telefone;

    @NotBlank(message = "Data de nascimento é obrigatória")
    @Pattern(
            regexp = "\\d{2}/\\d{2}/\\d{4}",
            message = "Data deve estar no formato dd/MM/yyyy"
    )
    @Column(name = "datanascimento", nullable = false)
    @Schema(description = "Data de nascimento do aluno", example = "01/01/2000")
    private String dataNascimento;

    @NotNull(message = "Peso é obrigatório")
    @Positive(message = "Peso deve ser maior que zero")
    @DecimalMax(value = "500.0", message = "Peso inválido")
    @Column(nullable = false)
    @Schema(description = "Peso do aluno", example = "80.0")
    private Float peso;

    @NotNull(message = "Altura é obrigatória")
    @Positive(message = "Altura deve ser maior que zero")
    @DecimalMax(value = "3.0", message = "Altura inválida")
    @Column(nullable = false)
    @Schema(description = "Altura do aluno", example = "1.80")
    private Float altura;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(mappedBy = "aluno")
    @JsonIgnore
    private List<Treino> treinos;
}
