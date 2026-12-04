package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Cycle;

public interface CycleRepository extends JpaRepository<Cycle, Long> {
}
