package testSaveMp.testSaveMp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import testSaveMp.testSaveMp.model.TelegramUserModel;

public interface TelegramUserRepository extends JpaRepository<TelegramUserModel, Long> {
    boolean existsByUserId(Long userId);
}
