package dev.mintserial.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.mintserial.entity.Coin;
import dev.mintserial.service.CoinCrawlerService;

@RestController
@RequestMapping("/api/coins")
public class CoinController {

    @Autowired
    private CoinCrawlerService crawlerService;

    @GetMapping("/crawl")
    public List<Coin> crawlCoins() {
        return crawlerService.crawlAustraliaCoins();
    }
}