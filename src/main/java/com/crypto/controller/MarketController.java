package com.crypto.controller;

import com.crypto.service.CoinService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MarketController {

        private final CoinService coinService;

        @GetMapping("/market")
        public String index(
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "20") int size,
                        Model model) {

                try {
                        model.addAttribute("coins", coinService.getTopCoins(
                                        PageRequest.of(page, size, Sort.by("currentPrice.marketCap").descending())));
                } catch (Exception e) {
                        model.addAttribute("error", "Không thể lấy dữ liệu thị trường lúc này.");
                }

                model.addAttribute("metaTitle", "Thị trường Tiền điện tử | Giá Coin Hôm Nay | CoinPlus");
                model.addAttribute("metaDescription",
                                "Theo dõi giá tiền điện tử thời gian thực, vốn hóa thị trường và xu hướng biến động của Bitcoin, Ethereum và hàng nghìn altcoin khác.");

                return "market";
        }
}
