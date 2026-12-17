package sddi.metier;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sddi.entity.Enseignant;
import sddi.entity.Matiere;
import sddi.exception.IntrouvableException;
import sddi.exception.RegleMetierException;
import sddi.repository.EnseignantRepository;
import sddi.repository.MatiereRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class EnseignantService {

    private final EnseignantRepository enseignantRepository;
    private final MatiereRepository matiereRepository;

    public List<Enseignant> lister() {
        return enseignantRepository.findAll();
    }

    public Enseignant trouver(Long id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new IntrouvableException("Enseignant introuvable : " + id));
    }

    public Enseignant creer(Enseignant enseignant) {
        preparer(enseignant);
        enseignant.setId(null);
        return enseignantRepository.save(enseignant);
    }

    public Enseignant modifier(Long id, Enseignant saisie) {
        Enseignant existant = trouver(id);
        preparer(saisie);
        existant.setNom(saisie.getNom());
        existant.setPrenom(saisie.getPrenom());
        existant.setEmail(saisie.getEmail());
        existant.setSpecialite(saisie.getSpecialite());
        return enseignantRepository.save(existant);
    }

    public void supprimer(Long id) {
        Enseignant enseignant = trouver(id);
        List<Matiere> matieres = matiereRepository.findByEnseignantId(id);
        matieres.forEach(matiere -> matiere.setEnseignant(null));
        matiereRepository.saveAll(matieres);
        enseignantRepository.delete(enseignant);
    }

    private void preparer(Enseignant enseignant) {
        if (enseignant.getNom() == null || enseignant.getNom().isBlank()
                || enseignant.getPrenom() == null || enseignant.getPrenom().isBlank()) {
            throw new RegleMetierException("Le nom et le prénom de l'enseignant sont obligatoires.");
        }
        enseignant.setNom(enseignant.getNom().trim());
        enseignant.setPrenom(enseignant.getPrenom().trim());
        enseignant.setEmail(texteOuNull(enseignant.getEmail()));
        enseignant.setSpecialite(texteOuNull(enseignant.getSpecialite()));
    }

    private String texteOuNull(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            return null;
        }
        return valeur.trim();
    }
}
