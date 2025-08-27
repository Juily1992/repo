package pro.sky.telegrambot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.sky.telegrambot.model.NotificationTask;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificationTaskRepository extends JpaRepository<NotificationTask, Long> {


    // Найти все напоминания для конкретного чата в определённое время
    List<NotificationTask> findByChatIdAndNotificationDate(Long chatId, LocalDateTime notificationDate);

    // Найти все напоминания для чата (удобно для проверки)
    List<NotificationTask> findByChatId(Long chatId);

    // Найти все напоминания, которые нужно отправить ДО или В момент времени
    List<NotificationTask> findByNotificationDateLessThanEqual(LocalDateTime dateTime);

    // Находим все задачи, у которых дата совпадает с указанной минутой
    List<NotificationTask> findByNotificationDate(LocalDateTime notificationDate);
}