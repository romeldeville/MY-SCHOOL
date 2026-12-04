package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Groupe;

public interface GroupeRepository extends JpaRepository<Groupe, Long> {
}
