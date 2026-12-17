package sddi.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sddi.entity.Classe;
import sddi.entity.Etudiant;
import sddi.entity.Matiere;
import sddi.metier.ClasseService;
import sddi.metier.EtudiantService;
import sddi.metier.MatiereService;

@RestController
@RequestMapping(path = "/api/classes", produces = MediaType.APPLICATION_JSON_VALUE)
public class ClasseRest {

    private final ClasseService classeService;
    private final EtudiantService etudiantService;
    private final MatiereService matiereService;

    public ClasseRest(
            ClasseService classeService,
            EtudiantService etudiantService,
            MatiereService matiereService) {
        this.classeService = classeService;
        this.etudiantService = etudiantService;
        this.matiereService = matiereService;
    }

    @GetMapping
    public List<Classe> lister() {
        return classeService.lister();
    }

    @GetMapping("/{id}")
    public Classe trouver(@PathVariable("id") Long id) {
        return classeService.trouver(id);
    }

    @GetMapping("/{id}/etudiants")
    public List<Etudiant> etudiants(@PathVariable("id") Long id) {
        return etudiantService.listerParClasse(id);
    }

    @GetMapping("/{id}/matieres")
    public List<Matiere> matieres(@PathVariable("id") Long id) {
        return matiereService.listerParClasse(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Classe> creer(@RequestBody Classe classe) {
        return ResponseEntity.status(HttpStatus.CREATED).body(classeService.creer(classe));
    }

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Classe modifier(@PathVariable("id") Long id, @RequestBody Classe classe) {
        return classeService.modifier(id, classe);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable("id") Long id) {
        classeService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
