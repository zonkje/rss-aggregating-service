package com.szymek.rss_aggregating_service.service;

import com.szymek.rss_aggregating_service.dto.RssItemDto;
import com.szymek.rss_aggregating_service.model.Article;
import com.szymek.rss_aggregating_service.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository repository;

    public void saveFromDto(RssItemDto dto) {
        if (repository.existsByUrl(dto.getLink())) {
            log.debug("Duplicate, skipping: {}", dto.getLink());
            return;
        }
        //TODO: Think it over - where to put building logic: builder class, entity class, extract here to private method?
        Article article = Article.builder()
                .title(dto.getTitle())
                .url(dto.getLink())
                .summary(dto.getDescription())
                .author(dto.getAuthor())
                .publishedAt(dto.getPublishedDate())
                .source(dto.getSource())
                .ingestedAt(Instant.now())
                .build();
        repository.save(article);
        log.info("Saved article: {}", article.getTitle());
    }
}