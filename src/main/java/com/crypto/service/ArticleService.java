package com.crypto.service;

import com.crypto.dto.ArticleDTO;
import com.crypto.entity.Article;
import com.crypto.mapper.ArticleMapper;
import com.crypto.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final ArticleMapper articleMapper;

    @Transactional(readOnly = true)
    @Cacheable(value = "latestNews", key = "#pageable.pageNumber + '-' + T(org.springframework.context.i18n.LocaleContextHolder).getLocale().getLanguage()")
    public java.util.List<ArticleDTO> getLatestNewsList(Pageable pageable) {
        String lang = LocaleContextHolder.getLocale().getLanguage();
        return articleRepository.findByStatusOrderByPublishedAtDesc(Article.Status.PUBLISHED, pageable)
                .map(article -> articleMapper.toDto(article, lang))
                .getContent();
    }

    @Transactional(readOnly = true)
    public Page<ArticleDTO> getLatestNews(Pageable pageable) {
        String lang = LocaleContextHolder.getLocale().getLanguage();
        return articleRepository.findByStatusOrderByPublishedAtDesc(Article.Status.PUBLISHED, pageable)
                .map(article -> articleMapper.toDto(article, lang));
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "article", key = "#slug + '-' + T(org.springframework.context.i18n.LocaleContextHolder).getLocale().getLanguage()")
    public ArticleDTO getArticleBySlug(String slug) {
        String lang = LocaleContextHolder.getLocale().getLanguage();
        return articleRepository.findBySlug(slug)
                .map(article -> articleMapper.toDto(article, lang))
                .orElseThrow(() -> new RuntimeException("Article not found"));
    }
}
