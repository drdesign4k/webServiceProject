package sddi.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MoyenneEtudiant {

    private Long etudiantId;
    private String nomComplet;
    private double moyenneGenerale;
    private List<MoyenneMatiere> details;
}
