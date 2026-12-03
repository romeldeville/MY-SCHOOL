package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Section;

public interface SectionRepository extends JpaRepository<Section, Long> {
}
