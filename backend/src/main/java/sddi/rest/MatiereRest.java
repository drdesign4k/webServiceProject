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
import sddi.dto.MatiereRequest;
import sddi.entity.Matiere;
import sddi.entity.Note;
import sddi.metier.MatiereService;
import sddi.metier.NoteService;

@RestController
@RequestMapping(path = "/api/matieres", produces = MediaType.APPLICATION_JSON_VALUE)
public class MatiereRest {

    private final MatiereService matiereService;
    private final NoteService noteService;

    public MatiereRest(MatiereService matiereService, NoteService noteService) {
        this.matiereService = matiereService;
        this.noteService = noteService;
    }

    @GetMapping
    public List<Matiere> lister() {
        return matiereService.lister();
    }

    @GetMapping("/{id}")
    public Matiere trouver(@PathVariable("id") Long id) {
        return matiereService.trouver(id);
    }

    @GetMapping("/{id}/notes")
    public List<Note> notes(@PathVariable("id") Long id) {
        return noteService.listerParMatiere(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Matiere> creer(@Valid @RequestBody MatiereRequest saisie) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matiereService.creer(saisie));
    }

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Matiere modifier(@PathVariable("id") Long id, @Valid @RequestBody MatiereRequest saisie) {
        return matiereService.modifier(id, saisie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable("id") Long id) {
        matiereService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
