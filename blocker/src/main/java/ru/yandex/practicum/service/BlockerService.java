package ru.yandex.practicum.service;

public interface BlockerService {

    Boolean getBlock(Long accountId);

    void save(Long accountId);

    void block();

}
