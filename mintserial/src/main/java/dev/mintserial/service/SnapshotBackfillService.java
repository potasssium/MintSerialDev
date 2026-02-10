package dev.mintserial.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dev.mintserial.repository.CoinPriceSnapshotRepository;

@Service
public class SnapshotBackfillService {

    private static final Logger log = LoggerFactory.getLogger(SnapshotBackfillService.class);

    private final CoinPriceSnapshotRepository snapshotRepository;

    public SnapshotBackfillService(CoinPriceSnapshotRepository snapshotRepository) {
        this.snapshotRepository = snapshotRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void backfill() {
        int updated = snapshotRepository.backfillNullKindToCatalog();
        if (updated > 0) {
            log.info("Backfilled kind='CATALOG' for {} coin_price_snapshot rows", updated);
        }
    }
}


