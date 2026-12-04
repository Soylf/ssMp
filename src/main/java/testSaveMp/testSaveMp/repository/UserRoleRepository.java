package testSaveMp.testSaveMp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import testSaveMp.testSaveMp.model.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    @Query(value = "SELECT EXISTS (SELECT 1 FROM user_roles WHERE role = :role)",
            nativeQuery = true)
    boolean existsByName(@Param("role") String role);
}
