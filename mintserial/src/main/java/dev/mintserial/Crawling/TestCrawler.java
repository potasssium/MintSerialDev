package dev.mintserial.Crawling;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCrawler {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://coinstrail.com/catalog/australia");

        Thread.sleep(5000);

        List<WebElement> coins = driver.findElements(By.cssSelector(".product-item"));

        for (WebElement coin : coins) {
            String title = coin.findElement(By.cssSelector(".product-title")).getText();
            String price = coin.findElement(By.cssSelector(".price")).getText();

            System.out.println(title + " — " + price);
        }

        driver.quit();
    }
}

