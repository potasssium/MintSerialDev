package dev.mintserial.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CoinStatsDto {
    private Long coinId;
    private long catalogSnapshotCount;
    private BigDecimal catalogAveragePrice;
    private long askSnapshotCount;
    private BigDecimal askAveragePrice;
    private long soldSnapshotCount;
    private BigDecimal soldAveragePrice;
    private BigDecimal latestPrice;
    private LocalDateTime after;

    public CoinStatsDto() {}

    public Long getCoinId() { return coinId; }

    public long getCatalogSnapshotCount() { return catalogSnapshotCount; }

    public BigDecimal getCatalogAveragePrice() { return catalogAveragePrice; }

    public long getAskSnapshotCount() { return askSnapshotCount; }

    public BigDecimal getAskAveragePrice() { return askAveragePrice; }

    public long getSoldSnapshotCount() { return soldSnapshotCount; }

    public BigDecimal getSoldAveragePrice() { return soldAveragePrice; }

    public BigDecimal getLatestPrice() { return latestPrice; }

    public LocalDateTime getAfter() { return after; }

    public void setCoinId(Long coinId) { this.coinId = coinId; }

    public void setCatalogSnapshotCount(long catalogSnapshotCount) { this.catalogSnapshotCount = catalogSnapshotCount; }

    public void setCatalogAveragePrice(BigDecimal catalogAveragePrice) { this.catalogAveragePrice = catalogAveragePrice; }

    public void setAskSnapshotCount(long askSnapshotCount) { this.askSnapshotCount = askSnapshotCount; }

    public void setAskAveragePrice(BigDecimal askAveragePrice) { this.askAveragePrice = askAveragePrice; }

    public void setSoldSnapshotCount(long soldSnapshotCount) { this.soldSnapshotCount = soldSnapshotCount; }

    public void setSoldAveragePrice(BigDecimal soldAveragePrice) { this.soldAveragePrice = soldAveragePrice; }

    public void setLatestPrice(BigDecimal latestPrice) { this.latestPrice = latestPrice; }

    public void setAfter(LocalDateTime after) { this.after = after; }
}


