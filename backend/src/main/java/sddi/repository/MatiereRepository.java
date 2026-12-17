package sddi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import sddi.entity.Matiere;

public interface MatiereRepository extends JpaRepository<Matiere, Long> {

    List<Matiere> findByClasseId(Long classeId);

    List<Matiere> findByEnseignantId(Long enseignantId);

    boolean existsByClasseId(Long classeId);
}
