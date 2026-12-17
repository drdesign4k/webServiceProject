package sddi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MatiereRequest {

    @NotBlank
    @Size(max = 100)
    private String nom;

    @NotNull
    @DecimalMin(value = "0.1")
    private Double coefficient;

    @NotNull
    private Long classeId;

    private Long enseignantId;
}
