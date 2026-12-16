package com.realworld.bff.article;

import org.springframework.web.bind.annotation.RestController;

import com.realworld.bff.article.dto.ArticleDto;
import com.realworld.bff.article.dto.ArticleEnvelope;
import com.realworld.bff.article.dto.NewArticle;
import com.realworld.bff.article.dto.UpdateArticle;
import com.realworld.bff.security.CurrentUserId;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;




@RestController
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping("/articles")
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleEnvelope<ArticleDto> createArticle(@CurrentUserId Long userId, @Valid @RequestBody ArticleEnvelope<NewArticle> request) {
        return new ArticleEnvelope<>(articleService.create(userId, request.article()));
    }

    @GetMapping("/articles/{slug}")
    @ResponseStatus(HttpStatus.OK)
    public ArticleEnvelope<ArticleDto> getArticle(@CurrentUserId Long userId, @PathVariable String slug) {
        return new ArticleEnvelope<>(articleService.getArticle(slug, userId));
    }

    @PutMapping("/articles/{slug}")
    @ResponseStatus(HttpStatus.OK)
    public ArticleEnvelope<ArticleDto> updateArticle(@CurrentUserId Long userId, @PathVariable String slug, @Valid @RequestBody ArticleEnvelope<UpdateArticle> request) {
        return new ArticleEnvelope<>(articleService.update(slug, userId, request.article()));
    }

    @DeleteMapping("/articles/{slug}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteArticle(@CurrentUserId Long userId, @PathVariable String slug) {
        articleService.delete(slug, userId);
    }
}
