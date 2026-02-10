package dev.mintserial.service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class CrawlSchedulerService {

    private static final Logger log = LoggerFactory.getLogger(CrawlSchedulerService.class);

    private final CoinCrawlerService crawlerService;

    @Value("${mintserial.crawl.enabled:true}")
    private boolean enabled;

    /**
     * Default: every day at 03:00:00 (server local time).
     * Spring cron format here is: second minute hour day month day-of-week
     */
    @Value("${mintserial.crawl.cron:0 0 3 * * *}")
    private String cron;

    /**
     * Semicolon-separated entries: "sourceKey:target"
     * Example: "coinstrail:australia;coinstrail:usa"
     */
    @Value("${mintserial.crawl.targets:coinstrail:australia}")
    private String targetsConfig;

    @Value("${mintserial.crawl.delay-ms-between-targets:2000}")
    private long delayMsBetweenTargets;

    public CrawlSchedulerService(CoinCrawlerService crawlerService) {
        this.crawlerService = crawlerService;
    }

    @Scheduled(cron = "${mintserial.crawl.cron:0 0 3 * * *}")
    public void scheduledCrawl() {
        if (!enabled) {
            return;
        }

        List<String> targets = Arrays.stream(targetsConfig.split(";"))
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .distinct()
                .collect(Collectors.toList());

        if (targets.isEmpty()) {
            return;
        }

        log.info("Scheduled crawl starting (targets={}, delayMsBetweenTargets={})", targets, delayMsBetweenTargets);

        for (String entry : targets) {
            try {
                String[] parts = entry.split(":", 2);
                String source = parts[0].trim();
                String target = parts.length > 1 ? parts[1].trim() : null;
                log.info("Crawling source={} target={}", source, target);
                crawlerService.crawl(source, target);
            } catch (Exception e) {
                log.warn("Crawl failed for entry={}: {}", entry, e.getMessage());
            }

            if (delayMsBetweenTargets > 0) {
                try {
                    Thread.sleep(delayMsBetweenTargets);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        log.info("Scheduled crawl finished");
    }
}


