package com.crypto.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ArticleDTO {
    private Long id;
    private String slug;
    private String thumbnailUrl;
    private LocalDateTime publishedAt;

    // Localized fields
    private String title;
    private String content;
    private String language;

    private String categoryCode;
    private List<String> tags;
}
