package sddi.rest;

import java.util.List;

import jakarta.validation.Valid;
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
import sddi.dto.EtudiantRequest;
import sddi.dto.MoyenneEtudiant;
import sddi.entity.Etudiant;
import sddi.entity.Note;
import sddi.metier.EtudiantService;
import sddi.metier.NoteService;

@RestController
@RequestMapping(path = "/api/etudiants", produces = MediaType.APPLICATION_JSON_VALUE)
public class EtudiantRest {

    private final EtudiantService etudiantService;
    private final NoteService noteService;

    public EtudiantRest(EtudiantService etudiantService, NoteService noteService) {
        this.etudiantService = etudiantService;
        this.noteService = noteService;
    }

    @GetMapping
    public List<Etudiant> lister() {
        return etudiantService.lister();
    }

    @GetMapping("/{id}")
    public Etudiant trouver(@PathVariable("id") Long id) {
        return etudiantService.trouver(id);
    }

    @GetMapping("/{id}/notes")
    public List<Note> notes(@PathVariable("id") Long id) {
        return noteService.listerParEtudiant(id);
    }

    @GetMapping("/{id}/moyenne")
    public MoyenneEtudiant moyenne(@PathVariable("id") Long id) {
        return noteService.calculerMoyenne(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Etudiant> creer(@Valid @RequestBody EtudiantRequest saisie) {
        return ResponseEntity.status(HttpStatus.CREATED).body(etudiantService.creer(saisie));
    }

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Etudiant modifier(@PathVariable("id") Long id, @Valid @RequestBody EtudiantRequest saisie) {
        return etudiantService.modifier(id, saisie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable("id") Long id) {
        etudiantService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
