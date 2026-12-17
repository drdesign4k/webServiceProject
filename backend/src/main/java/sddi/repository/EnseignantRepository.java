package sddi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sddi.entity.Enseignant;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
}
