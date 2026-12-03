package testSaveMp.testSaveMp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import testSaveMp.testSaveMp.model.TelegramUserModel;

public interface UserRepository extends JpaRepository<TelegramUserModel, Long> {
    boolean existsByUserId(Long userId);
}
