package com.realworld.bff.article.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record ArticleEnvelope<T>(@Valid @NotNull T article) {

}
