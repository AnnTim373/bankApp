package ru.yandex.practicum.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.service.BlockerService;

@RestController
@RequestMapping("/blocker")
@RequiredArgsConstructor
public class BlockerController {

    private final BlockerService service;

    @GetMapping("/{accountId}")
    public Boolean getAccountBlock(@PathVariable("accountId") Long accountId) {
        return service.getBlock(accountId);
    }

    @PostMapping("/{accountId}")
    public void saveNewBlockInfo(@PathVariable("accountId") Long accountId) {
        service.save(accountId);
    }

}
