package dev.mintserial.Crawling;

import java.time.LocalDateTime;
import java.util.List;

/**
 * A pluggable source adapter (one per site / dataset).
 *
 * The adapter is responsible ONLY for fetching + parsing.
 * Persistence/upserts/snapshots are handled elsewhere.
 */
public interface CoinSourceCrawler {

    /**
     * A stable key identifying this source (e.g. "coinstrail", "wikidata", "ebay").
     */
    String sourceKey();

    /**
     * Crawl a "target" within a source. Meaning depends on the source:
     * - Coinstrail: country slug like "australia"
     * - Wikidata: query key/country Q-id/etc
     * - eBay: search query
     */
    List<CrawledCoin> crawl(String target, LocalDateTime observedAt);
}


