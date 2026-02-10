package dev.mintserial.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import dev.mintserial.entity.Coin;
import dev.mintserial.entity.CoinPriceSnapshot;

@Repository
public interface CoinPriceSnapshotRepository extends JpaRepository<CoinPriceSnapshot, Long> {
    List<CoinPriceSnapshot> findByCoinOrderByObservedAtDesc(Coin coin);

    Optional<CoinPriceSnapshot> findTopByCoinOrderByObservedAtDesc(Coin coin);

    List<CoinPriceSnapshot> findByCoinAndObservedAtAfterOrderByObservedAtDesc(Coin coin, LocalDateTime after);

    @Query("""
            select avg(s.price)
            from CoinPriceSnapshot s
            where s.coin = :coin
              and s.price is not null
              and (:kind is null or s.kind = :kind)
              and (:after is null or s.observedAt >= :after)
           """)
    Double averagePrice(@Param("coin") Coin coin, @Param("after") LocalDateTime after, @Param("kind") String kind);

    @Query("""
            select count(s)
            from CoinPriceSnapshot s
            where s.coin = :coin
              and s.price is not null
              and (:kind is null or s.kind = :kind)
              and (:after is null or s.observedAt >= :after)
           """)
    long countPricedSnapshots(@Param("coin") Coin coin, @Param("after") LocalDateTime after, @Param("kind") String kind);

    @Modifying
    @Query("update CoinPriceSnapshot s set s.kind = 'CATALOG' where s.kind is null")
    int backfillNullKindToCatalog();
}


