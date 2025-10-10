package ru.yandex.practicum.service;


import ru.yandex.practicum.dto.NotificationDTO;

public interface NotificationService {

    void sendNotification(NotificationDTO notificationDTO);

}
