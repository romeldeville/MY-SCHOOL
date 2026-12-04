package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.CoursEnseignant;

public interface CoursEnseignantRepository extends JpaRepository<CoursEnseignant, Long> {
}
