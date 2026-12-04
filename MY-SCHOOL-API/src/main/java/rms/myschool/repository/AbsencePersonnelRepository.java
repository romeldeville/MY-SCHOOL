package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.AbsencePersonnel;

public interface AbsencePersonnelRepository extends JpaRepository<AbsencePersonnel, Long> {
}
