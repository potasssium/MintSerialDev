package dev.mintserial.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(
        name = "coin_price_snapshot",
        indexes = {
                @Index(name = "idx_snapshot_coin_observed_at", columnList = "coin_id,observedAt")
        }
)
public class CoinPriceSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "coin_id", nullable = false)
    private Coin coin;

    private String source;

    /**
     * What kind of market observation this is.
     * Examples: CATALOG (price guide), ASK (active listings), SOLD (completed/sold listings)
     */
    private String kind;

    private String currency; // e.g. "USD", "AUD"

    private BigDecimal price;

    private LocalDateTime observedAt;

    public CoinPriceSnapshot() {}

    public Long getId() { return id; }

    public Coin getCoin() { return coin; }

    public String getSource() { return source; }

    public String getKind() { return kind; }

    public String getCurrency() { return currency; }

    public BigDecimal getPrice() { return price; }

    public LocalDateTime getObservedAt() { return observedAt; }

    public void setId(Long id) { this.id = id; }

    public void setCoin(Coin coin) { this.coin = coin; }

    public void setSource(String source) { this.source = source; }

    public void setKind(String kind) { this.kind = kind; }

    public void setCurrency(String currency) { this.currency = currency; }

    public void setPrice(BigDecimal price) { this.price = price; }

    public void setObservedAt(LocalDateTime observedAt) { this.observedAt = observedAt; }
}


