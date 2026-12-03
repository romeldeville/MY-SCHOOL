package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Pension;

public interface PensionRepository extends JpaRepository<Pension, Long> {
}
