package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Competence;

public interface CompetenceRepository extends JpaRepository<Competence, Long> {
}
