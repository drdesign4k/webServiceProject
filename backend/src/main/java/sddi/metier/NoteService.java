package sddi.metier;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sddi.dto.MoyenneEtudiant;
import sddi.dto.MoyenneMatiere;
import sddi.dto.NoteRequest;
import sddi.entity.Etudiant;
import sddi.entity.Matiere;
import sddi.entity.Note;
import sddi.exception.IntrouvableException;
import sddi.exception.RegleMetierException;
import sddi.repository.NoteRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final EtudiantService etudiantService;
    private final MatiereService matiereService;

    public List<Note> lister() {
        return noteRepository.findAll();
    }

    public List<Note> listerParEtudiant(Long etudiantId) {
        etudiantService.trouver(etudiantId);
        return noteRepository.findByEtudiantId(etudiantId);
    }

    public List<Note> listerParMatiere(Long matiereId) {
        matiereService.trouver(matiereId);
        return noteRepository.findByMatiereId(matiereId);
    }

    public Note trouver(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new IntrouvableException("Note introuvable : " + id));
    }

    public Note creer(NoteRequest saisie) {
        Note note = new Note();
        appliquer(note, saisie);
        return noteRepository.save(note);
    }

    public Note modifier(Long id, NoteRequest saisie) {
        Note note = trouver(id);
        appliquer(note, saisie);
        return noteRepository.save(note);
    }

    public void supprimer(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new IntrouvableException("Note introuvable : " + id);
        }
        noteRepository.deleteById(id);
    }

    public MoyenneEtudiant calculerMoyenne(Long etudiantId) {
        Etudiant etudiant = etudiantService.trouver(etudiantId);
        List<Note> notes = noteRepository.findByEtudiantId(etudiantId);

        Map<Long, List<Note>> parMatiere = new LinkedHashMap<>();
        for (Note note : notes) {
            parMatiere.computeIfAbsent(note.getMatiere().getId(), id -> new ArrayList<>()).add(note);
        }

        List<MoyenneMatiere> details = new ArrayList<>();
        double sommePonderee = 0;
        double sommeCoefficients = 0;

        for (List<Note> groupe : parMatiere.values()) {
            Matiere matiere = groupe.get(0).getMatiere();
            double somme = 0;
            for (Note note : groupe) {
                somme += note.getValeur();
            }
            double moyenne = somme / groupe.size();
            double coefficient = matiere.getCoefficient();
            details.add(new MoyenneMatiere(matiere.getNom(), coefficient, arrondir(moyenne)));
            sommePonderee += moyenne * coefficient;
            sommeCoefficients += coefficient;
        }

        double generale = sommeCoefficients == 0 ? 0 : sommePonderee / sommeCoefficients;
        String nomComplet = etudiant.getPrenom() + " " + etudiant.getNom();
        return new MoyenneEtudiant(etudiant.getId(), nomComplet, arrondir(generale), details);
    }

    private void appliquer(Note note, NoteRequest saisie) {
        Etudiant etudiant = etudiantService.trouver(saisie.getEtudiantId());
        Matiere matiere = matiereService.trouver(saisie.getMatiereId());
        verifierMemeClasse(etudiant, matiere);

        note.setValeur(saisie.getValeur());
        note.setTypeEvaluation(saisie.getTypeEvaluation());
        note.setDateEvaluation(saisie.getDateEvaluation());
        note.setEtudiant(etudiant);
        note.setMatiere(matiere);
    }

    private void verifierMemeClasse(Etudiant etudiant, Matiere matiere) {
        if (etudiant.getClasse() == null) {
            throw new RegleMetierException("L'étudiant n'est inscrit dans aucune classe.");
        }
        if (!etudiant.getClasse().getId().equals(matiere.getClasse().getId())) {
            throw new RegleMetierException("La matière n'appartient pas à la classe de l'étudiant.");
        }
    }

    private double arrondir(double valeur) {
        return Math.round(valeur * 100.0) / 100.0;
    }
}
