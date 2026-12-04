package testSaveMp.testSaveMp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import testSaveMp.testSaveMp.model.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    boolean existsByRole(String role);
}
