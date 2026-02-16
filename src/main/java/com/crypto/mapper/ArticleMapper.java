package com.crypto.mapper;

import com.crypto.dto.ArticleDTO;
import com.crypto.dto.CategoryDTO;
import com.crypto.entity.Article;
import com.crypto.entity.ArticleTranslation;
import com.crypto.entity.Tag;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ArticleMapper {

    @Mapping(source = "article.category", target = "category")
    @Mapping(source = "article.category.code", target = "categoryCode")
    @Mapping(source = "article.tags", target = "tags", qualifiedByName = "mapTags")
    @Mapping(target = "title", expression = "java(getTranslation(article, lang).getTitle())")
    @Mapping(target = "content", expression = "java(getTranslation(article, lang).getContent())")
    @Mapping(target = "language", source = "lang")
    ArticleDTO toDto(Article article, String lang);

    @Named("mapTags")
    default List<String> mapTags(List<Tag> tags) {
        if (tags == null)
            return null;
        return tags.stream().map(Tag::getName).collect(Collectors.toList());
    }

    default ArticleTranslation getTranslation(Article article, String lang) {
        if (article.getTranslations() == null)
            return new ArticleTranslation();
        return article.getTranslations().stream()
                .filter(t -> t.getLanguage().equals(lang))
                .findFirst()
                .orElse(article.getTranslations().stream()
                        .filter(t -> t.getLanguage().equals("en")) // Fallback to EN
                        .findFirst()
                        .orElse(new ArticleTranslation()));
    }
}
