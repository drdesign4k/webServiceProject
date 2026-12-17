package sddi.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import sddi.entity.TypeEvaluation;

@Getter
@Setter
public class NoteRequest {

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("20.0")
    private Double valeur;

    @NotNull
    private TypeEvaluation typeEvaluation;

    private LocalDate dateEvaluation;

    @NotNull
    private Long etudiantId;

    @NotNull
    private Long matiereId;
}
