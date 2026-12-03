package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Examen;

public interface ExamenRepository extends JpaRepository<Examen, Long> {
}
