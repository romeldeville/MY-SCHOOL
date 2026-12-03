package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Frais;

public interface FraisRepository extends JpaRepository<Frais, Long> {
}
