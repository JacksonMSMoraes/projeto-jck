package br.csi.projeto_jck.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "Entidade que representa um exercício no sistema")
public class Exercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Schema(description = "UUID público do exercício", example = "edddd513-9ecd-45ac-8387-16256eae723b")
    private UUID uuid;

    @NotBlank
    @Column(nullable = false)
    @Schema(description = "Nome do exercício", example = "Agachamento livre")
    private String nome;

    @NotBlank
    @Column(name = "grupomuscular", nullable = false)
    @Schema(description = "Grupo muscular principal trabalhado pelo exercício", example = "Posteriores de coxa")
    private String grupoMuscular;

    @Schema(description = "Descrição detalhada de como executar o exercício corretamente (opcional)", example = "Flexionar os joelhos e quadris, descendo e subindo o corpo")
    private String descricao;
}
