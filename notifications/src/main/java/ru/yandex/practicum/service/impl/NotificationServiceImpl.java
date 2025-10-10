package ru.yandex.practicum.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.dto.NotificationDTO;
import ru.yandex.practicum.email.EmailSender;
import ru.yandex.practicum.service.NotificationService;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final EmailSender emailSender;

    public void sendNotification(NotificationDTO notificationDTO) {
        emailSender.sendEmail(notificationDTO.getEmail(), notificationDTO.getMessage());
    }

}
