package com.realworld.bff.article.dto;

import java.util.List;

import com.realworld.bff.common.NullOrNotBlank;

import jakarta.validation.constraints.Size;

public record UpdateArticle(
    @NullOrNotBlank @Size(max = 255) String title,
    @NullOrNotBlank String description,
    @NullOrNotBlank String body,
    List<String> tagList
) {

}
