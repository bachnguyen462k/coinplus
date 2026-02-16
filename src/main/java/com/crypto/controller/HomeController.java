package com.crypto.controller;

import com.crypto.dto.ArticleDTO;
import com.crypto.dto.CoinDTO;
import com.crypto.service.ArticleService;
import com.crypto.service.CoinService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CoinService coinService;
    private final ArticleService articleService;

    @GetMapping("/")
    public String home(Model model) {
        // Ticker & Top Gainers (Market Pulse)
        List<CoinDTO> topCoins;
        try {
            topCoins = coinService
                    .getTopCoinsList(PageRequest.of(0, 10, Sort.by("currentPrice.priceUsd").descending()));
        } catch (Exception e) {
            System.err.println("Error fetching top coins: " + e.getMessage());
            topCoins = java.util.Collections.emptyList();
        }

        model.addAttribute("topCoins", topCoins);
        model.addAttribute("tickerData", topCoins); // Reuse for ticker

        // Mock Top Gainers
        if (!topCoins.isEmpty()) {
            model.addAttribute("topGainers", topCoins.subList(0, Math.min(topCoins.size(), 5)));
        } else {
            model.addAttribute("topGainers", java.util.Collections.emptyList());
        }

        // Latest News (Grid Report)
        List<ArticleDTO> latestNewsList = java.util.Collections.emptyList();
        try {
            latestNewsList = articleService.getLatestNewsList(PageRequest.of(0, 6));
            System.out.println("HomeController: Fetched " + latestNewsList.size() + " articles.");
        } catch (Exception e) {
            System.err.println("Error fetching news: " + e.getMessage());
        }
        model.addAttribute("latestNews", latestNewsList);

        // Hero Article
        ArticleDTO heroArticle = latestNewsList.isEmpty() ? null : latestNewsList.get(0);
        model.addAttribute("heroArticle", heroArticle);

        // Quick News (Sidebar)
        model.addAttribute("quickNews",
                latestNewsList.size() > 1 ? latestNewsList.subList(1, Math.min(latestNewsList.size(), 4))
                        : java.util.Collections.emptyList());

        return "home";
    }
}
