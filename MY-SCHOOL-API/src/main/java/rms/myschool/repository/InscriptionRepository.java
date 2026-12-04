package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Inscription;

public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
}
