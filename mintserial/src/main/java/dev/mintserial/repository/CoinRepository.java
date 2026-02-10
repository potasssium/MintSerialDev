package dev.mintserial.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.mintserial.entity.Coin;


@Repository
public interface CoinRepository extends JpaRepository<Coin, Long> {
    // This gives us CRUD methods automatically
    Optional<Coin> findBySourceUrl(String sourceUrl);
}