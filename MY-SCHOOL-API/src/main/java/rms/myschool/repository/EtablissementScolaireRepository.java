package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.EtablissementScolaire;

public interface EtablissementScolaireRepository extends JpaRepository<EtablissementScolaire, Long> {
}
