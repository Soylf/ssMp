package testSaveMp.testSaveMp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import testSaveMp.testSaveMp.model.User;

public interface UserRepository extends JpaRepository<User,Long> {
}
