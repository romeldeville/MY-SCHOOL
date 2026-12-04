package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Personnel;

public interface PersonnelRepository extends JpaRepository<Personnel, Long> {
}
