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
        // In real app, we would have specific queries for gainers/losers
        List<CoinDTO> topCoins = coinService
                .getTopCoins(PageRequest.of(0, 10, Sort.by("currentPrice.marketCap").descending())).getContent();

        model.addAttribute("topCoins", topCoins);
        model.addAttribute("tickerData", topCoins); // Reuse for ticker

        // Mock Top Gainers (just taking the first 5 from top coins for demo, ideally
        // sorted by change24h)
        model.addAttribute("topGainers", topCoins.subList(0, Math.min(topCoins.size(), 5)));

        // Latest News (Grid Report)
        List<ArticleDTO> latestNews = articleService.getLatestNews(PageRequest.of(0, 6)).getContent();
        model.addAttribute("latestNews", latestNews);

        // Quick News (Sidebar)
        model.addAttribute("quickNews", latestNews.subList(0, Math.min(latestNews.size(), 3)));

        return "home";
    }
}
