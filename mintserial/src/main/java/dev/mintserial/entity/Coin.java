package dev.mintserial.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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

    private LocalDateTime crawledAt;

    public Coin() {}

    public Long getId() { return id; }

    public String getName() { return name; }

    public BigDecimal getPrice() { return price; }

    public LocalDateTime getCrawledAt() { return crawledAt; }

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setPrice(BigDecimal price) { this.price = price; }

    public void setCrawledAt(LocalDateTime crawledAt) { this.crawledAt = crawledAt; }

    private String imageUrl;

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

}
