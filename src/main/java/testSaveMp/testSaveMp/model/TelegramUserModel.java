package testSaveMp.testSaveMp.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Entity
@Setter
@Table(name = "telegram_users")
public class TelegramUserModel {
    @Id
    private Long userId;
    private String name;
    private boolean isActive = true;
}
