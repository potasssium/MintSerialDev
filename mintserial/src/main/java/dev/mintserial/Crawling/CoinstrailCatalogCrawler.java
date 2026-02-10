package dev.mintserial.Crawling;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

@Service
public class CoinstrailCatalogCrawler implements CoinSourceCrawler {

    private static final Pattern YEAR_PATTERN = Pattern.compile("\\b(\\d{4})\\b");

    @Override
    public String sourceKey() {
        return "coinstrail";
    }

    @Override
    public List<CrawledCoin> crawl(String target, LocalDateTime observedAt) {
        String slug = (target == null || target.isBlank()) ? "australia" : target.trim();
        String url = "https://coinstrail.com/catalog/" + slug;

        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("MintSerialDev/1.0 (educational crawler; contact: local)")
                    .timeout((int) Duration.ofSeconds(20).toMillis())
                    .get();

            Elements rows = doc.select("a.table-search__row[href]");
            List<CrawledCoin> out = new ArrayList<>();

            for (Element row : rows) {
                try {
                    String href = row.attr("href");
                    String sourceUrl = href.startsWith("http") ? href : ("https://coinstrail.com" + href);

                    String imageUrl = row.selectFirst("img.photo") != null
                            ? row.selectFirst("img.photo").attr("src")
                            : null;

                    Element desc = row.selectFirst("div.description");
                    String country = desc != null && desc.selectFirst(".description__country") != null
                            ? desc.selectFirst(".description__country").text().trim()
                            : null;

                    String name = null;
                    if (desc != null) {
                        Elements descLines = desc.select("> div");
                        if (descLines.size() >= 2) {
                            name = descLines.get(1).text().trim();
                        } else {
                            name = desc.text().trim();
                        }
                    }

                    Elements cells = row.select("span.table-search__cell");
                    String metal = cells.size() >= 3 ? cells.get(2).text().trim() : null;
                    String rawPrice = cells.size() >= 4 ? cells.get(3).text().trim() : null;
                    BigDecimal price = parsePrice(rawPrice);

                    CrawledCoin c = new CrawledCoin();
                    c.setSourceUrl(sourceUrl);
                    c.setName(name);
                    c.setYear(extractYearOrNull(name));
                    c.setCountry(country);
                    c.setMetal(metal);
                    c.setPrice(price);
                    c.setCurrency("USD"); // page shows "$" currently; adjust per-source if needed
                    c.setImageUrl(imageUrl);
                    c.setObservedAt(observedAt);

                    out.add(c);
                } catch (Exception ignored) {
                    // Skip row if structure differs
                }
            }

            return out;
        } catch (Exception e) {
            throw new RuntimeException("Failed to crawl " + url + ": " + e.getMessage(), e);
        }
    }

    private static BigDecimal parsePrice(String rawPrice) {
        if (rawPrice == null) return null;
        String cleaned = rawPrice.replaceAll("[^0-9.]", "");
        if (cleaned.isBlank()) return null;
        try {
            return new BigDecimal(cleaned);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Integer extractYearOrNull(String text) {
        if (text == null) return null;
        Matcher m = YEAR_PATTERN.matcher(text);
        if (!m.find()) return null;
        try {
            return Integer.parseInt(m.group(1));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}


