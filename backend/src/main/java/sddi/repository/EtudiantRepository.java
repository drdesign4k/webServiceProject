package sddi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import sddi.entity.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    List<Etudiant> findByClasseId(Long classeId);

    boolean existsByClasseId(Long classeId);
}
