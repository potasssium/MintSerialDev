package dev.mintserial.controller;

import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.mintserial.entity.Coin;
import dev.mintserial.entity.CoinPriceSnapshot;
import dev.mintserial.service.CoinCrawlerService;
import dev.mintserial.controller.dto.CoinStatsDto;
import dev.mintserial.repository.CoinPriceSnapshotRepository;
import dev.mintserial.repository.CoinRepository;

@RestController
@RequestMapping("/api/coins")
public class CoinController {

    @Autowired
    private CoinCrawlerService crawlerService;

    @Autowired
    private CoinRepository coinRepository;

    @Autowired
    private CoinPriceSnapshotRepository snapshotRepository;

    @GetMapping
    public List<Coin> listCoins() {
        return coinRepository.findAll();
    }

    @GetMapping("/crawl")
    public List<Coin> crawlCoins(
            @RequestParam(required = false, defaultValue = "coinstrail") String source,
            @RequestParam(required = false) String target,
            @RequestParam(required = false) String country
    ) {
        // Backwards compat: if caller uses ?country=... treat it as target for Coinstrail
        String effectiveTarget = (target != null && !target.isBlank()) ? target : country;
        return crawlerService.crawl(source, effectiveTarget);
    }

    @GetMapping("/{id}/prices")
    public List<CoinPriceSnapshot> getPriceHistory(@org.springframework.web.bind.annotation.PathVariable Long id) {
        Coin coin = coinRepository.findById(id).orElseThrow();
        return snapshotRepository.findByCoinOrderByObservedAtDesc(coin);
    }

    @GetMapping("/{id}")
    public Coin getCoin(@org.springframework.web.bind.annotation.PathVariable Long id) {
        return coinRepository.findById(id).orElseThrow();
    }

    /**
     * Average price computed from price snapshots.
     * Optionally pass ?days=30 to average only last 30 days.
     */
    @GetMapping("/{id}/stats")
    public CoinStatsDto getStats(
            @org.springframework.web.bind.annotation.PathVariable Long id,
            @RequestParam(required = false) Integer days
    ) {
        Coin coin = coinRepository.findById(id).orElseThrow();
        LocalDateTime after = null;
        if (days != null && days > 0) {
            after = LocalDateTime.now().minusDays(days);
        }

        Double catalogAvg = snapshotRepository.averagePrice(coin, after, "CATALOG");
        long catalogCount = snapshotRepository.countPricedSnapshots(coin, after, "CATALOG");

        Double askAvg = snapshotRepository.averagePrice(coin, after, "ASK");
        long askCount = snapshotRepository.countPricedSnapshots(coin, after, "ASK");

        Double soldAvg = snapshotRepository.averagePrice(coin, after, "SOLD");
        long soldCount = snapshotRepository.countPricedSnapshots(coin, after, "SOLD");

        CoinStatsDto dto = new CoinStatsDto();
        dto.setCoinId(coin.getId());
        dto.setAfter(after);
        dto.setLatestPrice(coin.getPrice());

        dto.setCatalogSnapshotCount(catalogCount);
        dto.setCatalogAveragePrice(catalogAvg == null ? null : BigDecimal.valueOf(catalogAvg));

        dto.setAskSnapshotCount(askCount);
        dto.setAskAveragePrice(askAvg == null ? null : BigDecimal.valueOf(askAvg));

        dto.setSoldSnapshotCount(soldCount);
        dto.setSoldAveragePrice(soldAvg == null ? null : BigDecimal.valueOf(soldAvg));
        return dto;
    }
}