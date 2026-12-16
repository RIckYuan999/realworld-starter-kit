package com.realworld.bff.article;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.realworld.bff.article.dto.ArticleDto;
import com.realworld.bff.article.dto.NewArticle;
import com.realworld.bff.article.dto.UpdateArticle;
import com.realworld.bff.common.ApiException;
import com.realworld.bff.profile.ProfileService;
import com.realworld.bff.user.User;
import com.realworld.bff.user.UserRepository;


@Service
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;
    private final ProfileService profileService;

    public ArticleService(ArticleRepository articleRepository, UserRepository userRepository, ProfileService profileService) {
        this.articleRepository = articleRepository;
        this.userRepository = userRepository;
        this.profileService = profileService;
    }

    private Article findArticle(String slug) {
        return articleRepository.findBySlug(slug)
                .orElseThrow(() -> ApiException.notFound("article"));
    }

    private void ensureSlugAvailable(String slug) {
        if (slug.isEmpty()) {
            throw ApiException.unprocessable("title", "is invalid");
        }
        if (articleRepository.existsBySlug(slug)) {
            throw ApiException.conflict("title");
        }
    }

    private ArticleDto toDto(Article article, Long currentUserId) {
        return ArticleDto.from(article, profileService.toDto(article.getAuthor(), currentUserId));
    }

    @Transactional(readOnly = true)
    public ArticleDto getArticle(String slug, Long currentUserId) {
        return toDto(findArticle(slug), currentUserId);
    }

    @Transactional
    public ArticleDto create(Long currentUserId, NewArticle newArticle) {
        User author = userRepository.findById(currentUserId)
                    .orElseThrow(ApiException::invalidToken);
        String slug = SlugGenerator.from(newArticle.title());
        ensureSlugAvailable(slug);
        Article article = articleRepository.save(new Article(author, slug, newArticle.title(), newArticle.description(), newArticle.body()));
        return toDto(article, currentUserId);
    }

    private Article findOwnArticle(String slug, Long currentUserIdLong) {
        Article article = findArticle(slug);
        if (!article.getAuthor().getId().equals(currentUserIdLong)) {
            throw ApiException.forbidden("article");
        }
        return article;
    }

    @Transactional
    public ArticleDto update(String slug, Long currentUserId, UpdateArticle changes) {
        Article article = findOwnArticle(slug, currentUserId);
        String newSlug = changes.title() == null ? null : SlugGenerator.from(changes.title());
        if (newSlug != null && !newSlug.equals(article.getSlug())) {
            ensureSlugAvailable(newSlug);
        }
        article.update(newSlug, changes.title(), changes.description(), changes.body());
        return toDto(article, currentUserId);
    }

    @Transactional
    public void delete(String slug, Long currentUserId) {
        Article article = findOwnArticle(slug, currentUserId);
        articleRepository.delete(article);
    }
}
