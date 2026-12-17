package sddi.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MoyenneMatiere {

    private String matiere;
    private double coefficient;
    private double moyenne;
}
