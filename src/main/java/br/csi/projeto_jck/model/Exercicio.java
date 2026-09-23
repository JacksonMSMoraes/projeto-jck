package br.csi.projeto_jck.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "exercicio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidade que representa um exercício no sistema")
public class Exercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do exercício", example = "edddd513-9ecd-45ac-8387-16256eae723b")
    private UUID uuid;

    @NotBlank(message = "Nome do exercício é obrigatório")
    @Size(min = 3, max = 50, message = "Nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false)
    @Schema(description = "Nome do exercício", example = "Agachamento livre")
    private String nome;

    @NotBlank(message = "Grupo muscular é obrigatório")
    @Size(min = 3, max = 200, message = "Grupo muscular deve ter entre 3 e 200 caracteres")
    @Column(name = "grupomuscular", nullable = false)
    @Schema(description = "Grupo muscular principal trabalhado pelo exercício", example = "Posteriores de coxa")
    private String grupoMuscular;

    @NotBlank(message = "Nome do equipamento é obrigatório")
    @Size(min = 1, max = 80, message = "Nome do equipamento deve ter entre 1 e 80 caracteres")
    @Column(nullable = false)
    @Schema(description = "Equipamento utilizado para execução do exercício", example = "Halteres")
    private String equipamento;

    @Size(max = 400, message = "Descrição deve ter no máximo 400 caracteres")
    @Schema(
            description = "Descrição detalhada de como executar o exercício corretamente (opcional)",
            example = "Flexionar os joelhos e quadris, descendo e subindo o corpo"
    )
    private String descricao;
}
