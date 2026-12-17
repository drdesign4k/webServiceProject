package sddi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import sddi.entity.Note;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByEtudiantId(Long etudiantId);

    List<Note> findByMatiereId(Long matiereId);

    boolean existsByEtudiantId(Long etudiantId);

    boolean existsByMatiereId(Long matiereId);
}
