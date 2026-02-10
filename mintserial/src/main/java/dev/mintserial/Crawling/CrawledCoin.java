package dev.mintserial.Crawling;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Normalized crawl output from any source adapter.
 * This keeps parsing (site-specific) separate from persistence (shared).
 */
public class CrawledCoin {

    private String sourceUrl;
    private String name;
    private Integer year;
    private String country;
    private String metal;
    private BigDecimal price;
    private String currency;
    private String imageUrl;
    private LocalDateTime observedAt;

    public CrawledCoin() {}

    public String getSourceUrl() { return sourceUrl; }

    public String getName() { return name; }

    public Integer getYear() { return year; }

    public String getCountry() { return country; }

    public String getMetal() { return metal; }

    public BigDecimal getPrice() { return price; }

    public String getCurrency() { return currency; }

    public String getImageUrl() { return imageUrl; }

    public LocalDateTime getObservedAt() { return observedAt; }

    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public void setName(String name) { this.name = name; }

    public void setYear(Integer year) { this.year = year; }

    public void setCountry(String country) { this.country = country; }

    public void setMetal(String metal) { this.metal = metal; }

    public void setPrice(BigDecimal price) { this.price = price; }

    public void setCurrency(String currency) { this.currency = currency; }

    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public void setObservedAt(LocalDateTime observedAt) { this.observedAt = observedAt; }
}


