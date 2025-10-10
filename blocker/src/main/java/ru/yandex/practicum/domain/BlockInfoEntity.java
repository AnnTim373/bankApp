package ru.yandex.practicum.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@Table(schema = "blocker_schema", name = "account_block")
public class BlockInfoEntity {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "account_id")
    private Long accountId;

    @Column(name = "blocked")
    private Boolean blocked;

    public BlockInfoEntity(Long accountId) {
        this.accountId = accountId;
        this.blocked = false;
    }

}
