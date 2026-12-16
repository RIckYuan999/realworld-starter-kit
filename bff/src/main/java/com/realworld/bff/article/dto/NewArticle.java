package com.realworld.bff.article.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NewArticle(
    @NotBlank @Size(max = 255) String title,
    @NotBlank String description,
    @NotBlank String body,
    List<String> tagList
) {

}
