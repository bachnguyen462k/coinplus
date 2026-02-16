package com.crypto.dto;

import java.io.Serializable;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ArticleDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String slug;
    private String thumbnailUrl;
    private LocalDateTime publishedAt;

    // Localized fields
    private String title;
    private String content;
    private String language;
    private String authorName;
    private String authorImageUrl;

    private String categoryCode;
    private CategoryDTO category;
    private List<String> tags;
}
