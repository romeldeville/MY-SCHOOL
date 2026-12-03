package rms.myschool.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rms.myschool.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
