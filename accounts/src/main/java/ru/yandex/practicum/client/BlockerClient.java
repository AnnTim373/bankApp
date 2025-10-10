package ru.yandex.practicum.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.service.ClientService;

@Service
@Slf4j
@RequiredArgsConstructor
public class BlockerClient {

    private final ClientService clientService;

    @Value("${resource.alias.blocker}")
    private String resourceAlias;

    public void saveBlockInfo(Long accountId) {
        String endpoint = "/" + accountId;
        clientService.post(resourceAlias, endpoint, Void.class);
    }

    public boolean getBlockInfo(Long accountId) {
        String endpoint = "/" + accountId;
        return clientService.get(resourceAlias, endpoint, Boolean.class);
    }

}
