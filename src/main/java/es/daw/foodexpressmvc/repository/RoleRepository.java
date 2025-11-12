package es.daw.foodexpressmvc.repository;

import es.daw.foodexpressmvc.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {
}
