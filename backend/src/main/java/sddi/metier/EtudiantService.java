package sddi.metier;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sddi.dto.EtudiantRequest;
import sddi.entity.Classe;
import sddi.entity.Etudiant;
import sddi.exception.ConflitMetierException;
import sddi.exception.IntrouvableException;
import sddi.repository.EtudiantRepository;
import sddi.repository.NoteRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final NoteRepository noteRepository;
    private final ClasseService classeService;

    public List<Etudiant> lister() {
        return etudiantRepository.findAll();
    }

    public List<Etudiant> listerParClasse(Long classeId) {
        classeService.trouver(classeId);
        return etudiantRepository.findByClasseId(classeId);
    }

    public Etudiant trouver(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new IntrouvableException("Étudiant introuvable : " + id));
    }

    public Etudiant creer(EtudiantRequest saisie) {
        Etudiant etudiant = new Etudiant();
        appliquer(etudiant, saisie);
        return etudiantRepository.save(etudiant);
    }

    public Etudiant modifier(Long id, EtudiantRequest saisie) {
        Etudiant etudiant = trouver(id);
        appliquer(etudiant, saisie);
        return etudiantRepository.save(etudiant);
    }

    public void supprimer(Long id) {
        Etudiant etudiant = trouver(id);
        if (noteRepository.existsByEtudiantId(id)) {
            throw new ConflitMetierException(
                    "Impossible de supprimer cet étudiant : il possède encore des notes.");
        }
        etudiantRepository.delete(etudiant);
    }

    private void appliquer(Etudiant etudiant, EtudiantRequest saisie) {
        etudiant.setNom(saisie.getNom().trim());
        etudiant.setPrenom(saisie.getPrenom().trim());
        etudiant.setEmail(texteOuNull(saisie.getEmail()));
        etudiant.setDateNaissance(saisie.getDateNaissance());
        if (saisie.getClasseId() == null) {
            etudiant.setClasse(null);
        } else {
            Classe classe = classeService.trouver(saisie.getClasseId());
            etudiant.setClasse(classe);
        }
    }

    private String texteOuNull(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            return null;
        }
        return valeur.trim();
    }
}
