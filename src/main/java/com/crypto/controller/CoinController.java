package com.crypto.controller;

import com.crypto.dto.CoinDTO;
import com.crypto.service.CoinService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/coin")
@RequiredArgsConstructor
public class CoinController {

    private final CoinService coinService;

    @GetMapping("/{slug}")
    public String detail(@PathVariable String slug, Model model) {
        try {
            CoinDTO coin = coinService.getCoinBySlug(slug);

            model.addAttribute("coin", coin);
            model.addAttribute("metaTitle", coin.getName() + " (" + coin.getSymbol() + ") Price & Chart | CoinPlus");
            model.addAttribute("metaDescription",
                    "Latest " + coin.getName() + " price, market cap, trading volume and analysis.");

            return "coin/detail";
        } catch (RuntimeException e) {
            return "redirect:/market?error=CoinNotFound";
        }
    }
}
