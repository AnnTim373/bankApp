package ru.yandex.practicum.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ru.yandex.practicum.domain.BlockInfoEntity;

public interface BlockerRepository extends JpaRepository<BlockInfoEntity, Long> {

    BlockInfoEntity findByAccountId(Long accountId);

    @Modifying
    @Query(value = "update blk.account_block set block = false where blocked = true", nativeQuery = true)
    void unblockAll();

    @Modifying
    @Query(value = "UPDATE blk.account_block \n" +
            "SET blocked = true \n" +
            "WHERE id IN (\n" +
            "    SELECT id \n" +
            "    FROM blk.account_block \n" +
            "    WHERE blocked = false \n" +
            "    ORDER BY RANDOM()\n" +
            "    LIMIT (\n" +
            "        SELECT FLOOR(COUNT(*) * 0.10) \n" +
            "        FROM blk.account_block \n" +
            "        WHERE blocked = false \n" +
            "    )\n" +
            ");", nativeQuery = true)
    void blockRandomAccounts();

}
