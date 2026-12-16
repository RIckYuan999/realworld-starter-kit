package com.realworld.bff.article.dto;

import java.time.Instant;
import java.util.List;

import com.realworld.bff.article.Article;
import com.realworld.bff.profile.dto.ProfileDto;

public record ArticleDto(
    String slug,
    String title,
    String description,
    String body,
    List<String> tagList,
    Instant createdAt,
    Instant updatedAt,
    boolean favorited,
    int favoritesCount,
    ProfileDto author
) {
    public static ArticleDto from(Article article, ProfileDto author) {
        return new ArticleDto(
            article.getSlug(),
            article.getTitle(),
            article.getDescription(),
            article.getBody(),
            List.of(),
            article.getCreatedAt(),
            article.getUpdatedAt(),
            false,
            0,
            author);
    }
}
