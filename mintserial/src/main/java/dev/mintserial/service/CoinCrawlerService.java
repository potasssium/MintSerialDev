package dev.mintserial.service;

import dev.mintserial.entity.Coin;
import dev.mintserial.repository.CoinRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CoinCrawlerService {

    @Autowired
    private CoinRepository coinRepository;

    public List<Coin> crawlAustraliaCoins() {

        // Headless Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");

        WebDriver driver = new ChromeDriver(options);

        try {

            driver.get("https://coinstrail.com/catalog/australia");

            // Wait for the coins container
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".year-page__item")
            ));

            // Grab all coins
            List<WebElement> coinsElements = driver.findElements(By.cssSelector(".year-page__item"));

            List<Coin> results = new ArrayList<>();

            for (WebElement coinElement : coinsElements) {
                try {
                    // Coin title
                    String title = coinElement
                            .findElement(By.cssSelector(".coin-card__title"))
                            .getText();

                    // Coin price
                    String rawPrice = coinElement
                            .findElement(By.cssSelector(".row .right"))
                            .getText();

                    // Clean price string: "$25,000" -> "25000"
                    String cleaned = rawPrice.replaceAll("[^0-9.]", "");
                    BigDecimal price = cleaned.isEmpty() ? BigDecimal.ZERO : new BigDecimal(cleaned);

                    // Optional: image URL
                    String imageUrl = coinElement
                            .findElement(By.cssSelector(".coin-card__img-item img"))
                            .getAttribute("src");

                    // Build entity
                    Coin coin = new Coin();
                    coin.setName(title);
                    coin.setPrice(price);
                    coin.setImageUrl(imageUrl);   // Add field to Coin if not already
                    coin.setCrawledAt(LocalDateTime.now());

                    results.add(coin);

                } catch (Exception e) {
                    // Skip coins if something fails
                    System.out.println("Skipping a coin due to missing data: " + e.getMessage());
                }
            }

            // Save to database
            coinRepository.saveAll(results);

            return results;

        } finally {
            driver.quit();
        }
    }
}
