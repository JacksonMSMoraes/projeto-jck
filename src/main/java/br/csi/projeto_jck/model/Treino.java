package br.csi.projeto_jck.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "treino")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidade que representa um treino no sistema")
public class Treino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do treino", example = "edddd513-9ecd-45ac-8387-16256eae723h")
    private UUID uuid;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 1, max = 120, message = "Nome deve ter entre 1 e 120 caracteres")
    @Column(nullable = false)
    @Schema(description = "Nome do treino", example = "Treino A")
    private String nome;

    @NotBlank(message = "Data de criação é obrigatória")
    @Pattern(
            regexp = "\\d{2}/\\d{2}/\\d{4}",
            message = "Data deve estar no formato dd/MM/yyyy"
    )
    @Column(name = "datacriacao", nullable = false)
    @Schema(description = "Data de criação do treino", example = "09/09/2020")
    private String dataCriacao;

    @NotBlank(message = "Dia da semana é obrigatório")
    @Column(name = "diasemana", length = 15)
    @Schema(description = "Dia da semana do treino", example = "Segunda")
    private String diaSemana;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;
}
