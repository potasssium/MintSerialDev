package dev.mintserial.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Coin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private BigDecimal price;

    /**
     * Metal purity (e.g. 0.999). Defaults to 0 to satisfy older DB schemas where this column is NOT NULL.
     */
    private BigDecimal purity = BigDecimal.ZERO;

    /**
     * Coin weight in troy ounces. Defaults to 0 to satisfy older DB schemas where this column is NOT NULL.
     */
    private BigDecimal weightOz = BigDecimal.ZERO;

    /**
     * Coin year. Defaults to 0 to satisfy older DB schemas where this column is NOT NULL.
     */
    private Integer year = 0;

    private LocalDateTime crawledAt;

    private String source;

    @Column(length = 512, unique = true)
    private String sourceUrl;

    private String country;

    private String metal;

    public Coin() {}

    public Long getId() { return id; }

    public String getName() { return name; }

    public BigDecimal getPrice() { return price; }

    public BigDecimal getPurity() { return purity; }

    public BigDecimal getWeightOz() { return weightOz; }

    public Integer getYear() { return year; }

    public LocalDateTime getCrawledAt() { return crawledAt; }

    public String getSource() { return source; }

    public String getSourceUrl() { return sourceUrl; }

    public String getCountry() { return country; }

    public String getMetal() { return metal; }

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setPrice(BigDecimal price) { this.price = price; }

    public void setPurity(BigDecimal purity) { this.purity = purity; }

    public void setWeightOz(BigDecimal weightOz) { this.weightOz = weightOz; }

    public void setYear(Integer year) { this.year = year; }

    public void setCrawledAt(LocalDateTime crawledAt) { this.crawledAt = crawledAt; }

    public void setSource(String source) { this.source = source; }

    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public void setCountry(String country) { this.country = country; }

    public void setMetal(String metal) { this.metal = metal; }

    private String imageUrl;

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

}
