package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.InformationsPersonnel;

public interface InformationsPersonnelRepository extends JpaRepository<InformationsPersonnel, Long> {
}
