package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Discipline;

public interface DisciplineRepository extends JpaRepository<Discipline, Long> {
}
