package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Paiement;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}
