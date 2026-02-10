package dev.mintserial.Crawling;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Placeholder crawlers for sources that typically require official APIs, subscriptions,
 * or explicit permission to scrape. This keeps the codebase ready while preventing
 * accidental ToS/robots violations.
 */
public class UnsupportedSourceCrawler implements CoinSourceCrawler {

    private final String key;
    private final String message;

    public UnsupportedSourceCrawler(String key, String message) {
        this.key = key;
        this.message = message;
    }

    @Override
    public String sourceKey() {
        return key;
    }

    @Override
    public List<CrawledCoin> crawl(String target, LocalDateTime observedAt) {
        throw new UnsupportedOperationException(message);
    }
}


