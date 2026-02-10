package dev.mintserial.service;

import dev.mintserial.Crawling.CoinSourceCrawler;
import dev.mintserial.Crawling.CrawledCoin;
import dev.mintserial.entity.Coin;
import dev.mintserial.entity.CoinPriceSnapshot;
import dev.mintserial.repository.CoinPriceSnapshotRepository;
import dev.mintserial.repository.CoinRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CoinCrawlerService {

    @Autowired
    private CoinRepository coinRepository;

    @Autowired
    private CoinPriceSnapshotRepository snapshotRepository;

    private final Map<String, CoinSourceCrawler> crawlersByKey = new HashMap<>();

    public CoinCrawlerService(List<CoinSourceCrawler> crawlers) {
        for (CoinSourceCrawler c : crawlers) {
            crawlersByKey.put(c.sourceKey(), c);
        }
    }

    /**
     * Crawl a target using a specific source adapter and persist results.
     */
    public List<Coin> crawl(String sourceKey, String target) {
        if (sourceKey == null || sourceKey.isBlank()) {
            throw new IllegalArgumentException("sourceKey is required");
        }
        CoinSourceCrawler crawler = crawlersByKey.get(sourceKey.trim());
        if (crawler == null) {
            throw new IllegalArgumentException("Unknown sourceKey: " + sourceKey);
        }

        LocalDateTime observedAt = LocalDateTime.now();
        List<CrawledCoin> crawled = crawler.crawl(target, observedAt);

        try {
            List<Coin> results = new ArrayList<>();

            for (CrawledCoin row : crawled) {
                try {
                    String sourceUrl = row.getSourceUrl();
                    if (sourceUrl == null || sourceUrl.isBlank()) continue;

                    Coin coin = upsertBySourceUrl(sourceUrl);
                    coin.setSource(sourceKey);
                    coin.setSourceUrl(sourceUrl);
                    coin.setName(row.getName());
                    coin.setYear(row.getYear() == null ? 0 : row.getYear());
                    coin.setCountry(row.getCountry());
                    coin.setMetal(row.getMetal());
                    coin.setPrice(row.getPrice());
                    coin.setImageUrl(row.getImageUrl());
                    coin.setCrawledAt(observedAt);

                    results.add(coin);
                } catch (Exception ignored) {
                    // Skip row if structure differs
                }
            }

            List<Coin> savedCoins = coinRepository.saveAll(results);

            // Append price snapshots (time-series) with a small dedupe guard to avoid spamming identical points.
            for (Coin coin : savedCoins) {
                if (coin.getPrice() == null) continue;

                // If the last snapshot is very recent and same price, skip
                Optional<CoinPriceSnapshot> last = snapshotRepository.findTopByCoinOrderByObservedAtDesc(coin);
                if (last.isPresent()) {
                    CoinPriceSnapshot prev = last.get();
                    boolean samePrice = prev.getPrice() != null && prev.getPrice().compareTo(coin.getPrice()) == 0;
                    boolean recent = prev.getObservedAt() != null
                            && prev.getObservedAt().isAfter(observedAt.minusHours(6));
                    if (samePrice && recent) {
                        continue;
                    }
                }

                CoinPriceSnapshot snap = new CoinPriceSnapshot();
                snap.setCoin(coin);
                snap.setSource(coin.getSource());
                snap.setKind("CATALOG");
                // Prefer currency from adapter if we can infer it later; default to USD for now.
                snap.setCurrency("USD");
                snap.setPrice(coin.getPrice());
                snap.setObservedAt(observedAt);
                snapshotRepository.save(snap);
            }

            return savedCoins;
        } catch (Exception e) {
            throw new RuntimeException("Failed to crawl " + sourceKey + " target=" + target + ": " + e.getMessage(), e);
        }
    }

    /** Backwards-compatible helper. */
    public List<Coin> crawlCoinstrailCatalog(String countrySlug) {
        return crawl("coinstrail", countrySlug);
    }

    private Coin upsertBySourceUrl(String sourceUrl) {
        Optional<Coin> existing = coinRepository.findBySourceUrl(sourceUrl);
        return existing.orElseGet(Coin::new);
    }
}
