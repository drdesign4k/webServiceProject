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
import sddi.entity.Enseignant;
import sddi.entity.Matiere;
import sddi.metier.EnseignantService;
import sddi.metier.MatiereService;

@RestController
@RequestMapping(path = "/api/enseignants", produces = MediaType.APPLICATION_JSON_VALUE)
public class EnseignantRest {

    private final EnseignantService enseignantService;
    private final MatiereService matiereService;

    public EnseignantRest(EnseignantService enseignantService, MatiereService matiereService) {
        this.enseignantService = enseignantService;
        this.matiereService = matiereService;
    }

    @GetMapping
    public List<Enseignant> lister() {
        return enseignantService.lister();
    }

    @GetMapping("/{id}")
    public Enseignant trouver(@PathVariable("id") Long id) {
        return enseignantService.trouver(id);
    }

    @GetMapping("/{id}/matieres")
    public List<Matiere> matieres(@PathVariable("id") Long id) {
        return matiereService.listerParEnseignant(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Enseignant> creer(@RequestBody Enseignant enseignant) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enseignantService.creer(enseignant));
    }

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Enseignant modifier(@PathVariable("id") Long id, @RequestBody Enseignant enseignant) {
        return enseignantService.modifier(id, enseignant);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable("id") Long id) {
        enseignantService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
