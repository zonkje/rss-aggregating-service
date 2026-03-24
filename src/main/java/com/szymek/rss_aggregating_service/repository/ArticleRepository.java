package com.szymek.rss_aggregating_service.repository;

import com.szymek.rss_aggregating_service.model.Article;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ArticleRepository extends MongoRepository<Article, String> {
    boolean existsByUrl(String url);
}
