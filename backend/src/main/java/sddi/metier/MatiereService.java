package sddi.metier;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sddi.dto.MatiereRequest;
import sddi.entity.Enseignant;
import sddi.entity.Matiere;
import sddi.exception.ConflitMetierException;
import sddi.exception.IntrouvableException;
import sddi.repository.MatiereRepository;
import sddi.repository.NoteRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class MatiereService {

    private final MatiereRepository matiereRepository;
    private final NoteRepository noteRepository;
    private final ClasseService classeService;
    private final EnseignantService enseignantService;

    public List<Matiere> lister() {
        return matiereRepository.findAll();
    }

    public List<Matiere> listerParClasse(Long classeId) {
        classeService.trouver(classeId);
        return matiereRepository.findByClasseId(classeId);
    }

    public List<Matiere> listerParEnseignant(Long enseignantId) {
        enseignantService.trouver(enseignantId);
        return matiereRepository.findByEnseignantId(enseignantId);
    }

    public Matiere trouver(Long id) {
        return matiereRepository.findById(id)
                .orElseThrow(() -> new IntrouvableException("Matière introuvable : " + id));
    }

    public Matiere creer(MatiereRequest saisie) {
        Matiere matiere = new Matiere();
        appliquer(matiere, saisie);
        return matiereRepository.save(matiere);
    }

    public Matiere modifier(Long id, MatiereRequest saisie) {
        Matiere matiere = trouver(id);
        appliquer(matiere, saisie);
        return matiereRepository.save(matiere);
    }

    public void supprimer(Long id) {
        Matiere matiere = trouver(id);
        if (noteRepository.existsByMatiereId(id)) {
            throw new ConflitMetierException(
                    "Impossible de supprimer cette matière : elle possède encore des notes.");
        }
        matiereRepository.delete(matiere);
    }

    private void appliquer(Matiere matiere, MatiereRequest saisie) {
        matiere.setNom(saisie.getNom().trim());
        matiere.setCoefficient(saisie.getCoefficient());
        matiere.setClasse(classeService.trouver(saisie.getClasseId()));
        if (saisie.getEnseignantId() == null) {
            matiere.setEnseignant(null);
        } else {
            Enseignant enseignant = enseignantService.trouver(saisie.getEnseignantId());
            matiere.setEnseignant(enseignant);
        }
    }
}
