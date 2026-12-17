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
import sddi.dto.NoteRequest;
import sddi.entity.Note;
import sddi.metier.NoteService;

@RestController
@RequestMapping(path = "/api/notes", produces = MediaType.APPLICATION_JSON_VALUE)
public class NoteRest {

    private final NoteService noteService;

    public NoteRest(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping
    public List<Note> lister() {
        return noteService.lister();
    }

    @GetMapping("/{id}")
    public Note trouver(@PathVariable("id") Long id) {
        return noteService.trouver(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Note> creer(@Valid @RequestBody NoteRequest saisie) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.creer(saisie));
    }

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Note modifier(@PathVariable("id") Long id, @Valid @RequestBody NoteRequest saisie) {
        return noteService.modifier(id, saisie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable("id") Long id) {
        noteService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
