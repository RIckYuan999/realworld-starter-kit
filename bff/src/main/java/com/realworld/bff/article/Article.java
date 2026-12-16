package com.realworld.bff.article;

import java.time.Instant;

import com.realworld.bff.user.User;

import jakarta.persistence.*;

@Entity
@Table(name = "articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String slug;
    private String title;
    private String description;
    private String body;

    @ManyToOne(fetch = FetchType.LAZY)
    private User author;

    private Instant createdAt;
    private Instant updatedAt;

    protected Article() {}
    
    public Article(User author, String slug, String title, String description, String body) {
        this.author = author;
        this.slug = slug;
        this.title = title;
        this.description = description;
        this.body = body;
        
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    public void update(String slug, String title, String description, String body) {
        if (slug != null) {
            this.slug = slug;
        }
        if (title != null) {
            this.title = title;
        }
        if (description != null) {
            this.description = description;
        }
        if (body != null) {
            this.body = body;
        }

        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }
    public String getSlug() {
        return slug;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getBody() {
        return body;
    }
    public User getAuthor() {
        return author;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
