package com.crypto.mapper;

import com.crypto.dto.ArticleDTO;
import com.crypto.dto.CategoryDTO;
import com.crypto.entity.Article;
import com.crypto.entity.Category;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-16T22:20:55+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Homebrew)"
)
@Component
public class ArticleMapperImpl implements ArticleMapper {

    @Override
    public ArticleDTO toDto(Article article, String lang) {
        if ( article == null && lang == null ) {
            return null;
        }

        ArticleDTO articleDTO = new ArticleDTO();

        if ( article != null ) {
            articleDTO.setCategory( categoryToCategoryDTO( article.getCategory() ) );
            articleDTO.setCategoryCode( articleCategoryCode( article ) );
            articleDTO.setTags( mapTags( article.getTags() ) );
            articleDTO.setId( article.getId() );
            articleDTO.setSlug( article.getSlug() );
            articleDTO.setThumbnailUrl( article.getThumbnailUrl() );
            articleDTO.setPublishedAt( article.getPublishedAt() );
        }
        articleDTO.setLanguage( lang );
        articleDTO.setTitle( getTranslation(article, lang).getTitle() );
        articleDTO.setContent( getTranslation(article, lang).getContent() );

        return articleDTO;
    }

    protected CategoryDTO categoryToCategoryDTO(Category category) {
        if ( category == null ) {
            return null;
        }

        CategoryDTO.CategoryDTOBuilder categoryDTO = CategoryDTO.builder();

        categoryDTO.id( category.getId() );
        categoryDTO.code( category.getCode() );

        return categoryDTO.build();
    }

    private String articleCategoryCode(Article article) {
        if ( article == null ) {
            return null;
        }
        Category category = article.getCategory();
        if ( category == null ) {
            return null;
        }
        String code = category.getCode();
        if ( code == null ) {
            return null;
        }
        return code;
    }
}
