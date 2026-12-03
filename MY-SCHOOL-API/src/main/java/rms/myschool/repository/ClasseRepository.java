package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Classe;

public interface ClasseRepository extends JpaRepository<Classe, Long> {
}
