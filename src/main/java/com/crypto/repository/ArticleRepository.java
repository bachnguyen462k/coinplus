package com.crypto.repository;

import com.crypto.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    @EntityGraph(attributePaths = { "translations", "category", "tags" })
    Optional<Article> findBySlug(String slug);

    @Query("SELECT a FROM Article a JOIN FETCH a.translations t WHERE a.status = 'PUBLISHED' AND t.language = :lang")
    Page<Article> findAllPublished(String lang, Pageable pageable);

    // Find latest news
    Page<Article> findByStatusOrderByPublishedAtDesc(Article.Status status, Pageable pageable);
}
