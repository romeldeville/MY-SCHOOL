package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Periode;

public interface PeriodeRepository extends JpaRepository<Periode, Long> {
}
