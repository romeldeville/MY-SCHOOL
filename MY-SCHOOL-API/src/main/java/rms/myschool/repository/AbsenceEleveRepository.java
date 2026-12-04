package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.AbsenceEleve;

public interface AbsenceEleveRepository extends JpaRepository<AbsenceEleve, Long> {
}
