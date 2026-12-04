package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.CompteUtilisateur;

public interface CompteUtilisateurRepository extends JpaRepository<CompteUtilisateur, Long> {
}
