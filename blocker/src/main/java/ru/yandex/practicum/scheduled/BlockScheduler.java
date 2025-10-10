package ru.yandex.practicum.scheduled;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.service.BlockerService;

@Component
@RequiredArgsConstructor
public class BlockScheduler {

    private final BlockerService service;

    @Scheduled(cron = "0 */10 * * * *")
    private void blockRandomAccounts() {
        service.block();
    }

}
