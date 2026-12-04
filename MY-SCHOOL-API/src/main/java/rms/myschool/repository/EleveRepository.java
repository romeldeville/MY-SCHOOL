package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Eleve;

public interface EleveRepository extends JpaRepository<Eleve, Long> {
}
