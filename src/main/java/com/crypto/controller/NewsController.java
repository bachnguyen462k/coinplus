package com.crypto.controller;

import com.crypto.dto.ArticleDTO;
import com.crypto.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final ArticleService articleService;

    @GetMapping("/{slug}")
    public String detail(@PathVariable String slug, Model model) {
        ArticleDTO article = articleService.getArticleBySlug(slug);

        model.addAttribute("article", article);
        model.addAttribute("metaTitle", article.getTitle() + " | CoinPlus News");
        // Simplified meta desc
        String desc = article.getContent().length() > 150 ? article.getContent().substring(0, 150) + "..."
                : article.getContent();
        model.addAttribute("metaDescription", desc);

        return "news/detail";
    }
}
