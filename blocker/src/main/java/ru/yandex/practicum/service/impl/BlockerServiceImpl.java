package ru.yandex.practicum.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.domain.BlockInfoEntity;
import ru.yandex.practicum.repository.BlockerRepository;
import ru.yandex.practicum.service.BlockerService;

@Service
@RequiredArgsConstructor
public class BlockerServiceImpl implements BlockerService {

    private final BlockerRepository repository;

    @Override
    public Boolean getBlock(Long accountId) {
        return repository.findByAccountId(accountId).getBlocked();
    }

    @Override
    public void save(Long accountId) {
        repository.save(new BlockInfoEntity(accountId));
    }

    @Override
    public void block() {
        repository.unblockAll();
        repository.blockRandomAccounts();
    }

}
