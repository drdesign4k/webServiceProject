package sddi.metier;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import sddi.entity.Classe;
import sddi.exception.ConflitMetierException;
import sddi.exception.IntrouvableException;
import sddi.exception.RegleMetierException;
import sddi.repository.ClasseRepository;
import sddi.repository.EtudiantRepository;
import sddi.repository.MatiereRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class ClasseService {

    private final ClasseRepository classeRepository;
    private final EtudiantRepository etudiantRepository;
    private final MatiereRepository matiereRepository;

    public List<Classe> lister() {
        return classeRepository.findAll();
    }

    public Classe trouver(Long id) {
        return classeRepository.findById(id)
                .orElseThrow(() -> new IntrouvableException("Classe introuvable : " + id));
    }

    public Classe creer(Classe classe) {
        verifier(classe);
        classe.setId(null);
        return classeRepository.save(classe);
    }

    public Classe modifier(Long id, Classe saisie) {
        Classe existante = trouver(id);
        verifier(saisie);
        existante.setNom(saisie.getNom().trim());
        existante.setNiveau(texteOuNull(saisie.getNiveau()));
        existante.setAnneeScolaire(saisie.getAnneeScolaire().trim());
        return classeRepository.save(existante);
    }

    public void supprimer(Long id) {
        trouver(id);
        if (etudiantRepository.existsByClasseId(id) || matiereRepository.existsByClasseId(id)) {
            throw new ConflitMetierException(
                    "Impossible de supprimer cette classe : elle contient encore des élèves ou des matières.");
        }
        classeRepository.deleteById(id);
    }

    private void verifier(Classe classe) {
        if (classe.getNom() == null || classe.getNom().isBlank()) {
            throw new RegleMetierException("Le nom de la classe est obligatoire.");
        }
        if (classe.getAnneeScolaire() == null || classe.getAnneeScolaire().isBlank()) {
            throw new RegleMetierException("L'année scolaire est obligatoire.");
        }
        classe.setNom(classe.getNom().trim());
        classe.setAnneeScolaire(classe.getAnneeScolaire().trim());
        classe.setNiveau(texteOuNull(classe.getNiveau()));
    }

    private String texteOuNull(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            return null;
        }
        return valeur.trim();
    }
}
