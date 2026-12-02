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
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "treinoexercicio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidade associativa responsável por relacionar um treino aos exercícios")
public class TreinoExercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do treinoexercicio", example = "edddd513-9ecd-45ac-8387-16256eae723j")
    private UUID uuid;

    @ManyToOne
    @JoinColumn(name = "treino_id", nullable = false)
    private Treino treino;

    @ManyToOne
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    @Column(nullable = false)
    @NotNull(message = "Número de séries é obrigatório")
    @Min(value = 1, message = "Quantidade mínima deve ser 1 série")
    @Max(value = 100, message = "Quantidade máxima deve ser 100 séries")
    @Schema(description = "Número de séries para o exercício", example = "3")
    private Integer series;

    @Column(nullable = false)
    @NotNull(message = "Número de repetições é obrigatório")
    @Min(value = 1, message = "Quantidade mínima deve ser 1 repetição")
    @Max(value = 1000, message = "Quantidade máxima deve ser 1000 repetições")
    @Schema(description = "Número de repetições para o exercício", example = "12")
    private Integer repeticoes;

    @Column(nullable = false)
    @NotNull(message = "Carga é obrigatória")
    @Positive(message = "Carga deve ser maior que zero")
    @DecimalMax(value = "999.00", message = "Carga inválida")
    @Schema(description = "Carga do Exercício em Kg", example = "2.50")
    private Float carga;

    @Column(nullable = false)
    @NotNull(message = "tempo de descanso é obrigatório")
    @Min(value = 1, message = "tempo mínima de descanso deve ser 1 segundo")
    @Max(value = 600, message = "Tempo máxima deve ser até 600 segundos")
    @Schema(description = "Tempo de descanso do exercício em segundos(s)", example = "60")
    private Integer descanso;
}
