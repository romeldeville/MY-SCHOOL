package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Niveau;

public interface NiveauRepository extends JpaRepository<Niveau, Long> {
}
