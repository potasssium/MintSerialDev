package dev.mintserial.Crawling;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SourceCrawlerConfig {

    @Bean
    public CoinSourceCrawler pcgsCrawlerPlaceholder() {
        return new UnsupportedSourceCrawler(
                "pcgs",
                "PCGS pricing pages are not implemented. Prefer an official API/permissioned feed; scraping may violate ToS."
        );
    }

    @Bean
    public CoinSourceCrawler greysheetCrawlerPlaceholder() {
        return new UnsupportedSourceCrawler(
                "greysheet",
                "Greysheet is typically subscription-based. Use an official feed/subscription export; scraping is not implemented."
        );
    }

    @Bean
    public CoinSourceCrawler coinsAndCanadaCrawlerPlaceholder() {
        return new UnsupportedSourceCrawler(
                "coinsandcanada",
                "CoinsAndCanada crawler not implemented yet. We can add it after confirming robots/ToS and agreeing on fields to extract."
        );
    }

    @Bean
    public CoinSourceCrawler ebayCrawlerPlaceholder() {
        return new UnsupportedSourceCrawler(
                "ebay",
                "eBay crawling should be done via official eBay APIs (requires App ID/OAuth). Placeholder only."
        );
    }
}


