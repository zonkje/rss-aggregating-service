package com.szymek.rss_aggregating_service.consumer;

import com.szymek.rss_aggregating_service.dto.RssItemDto;
import com.szymek.rss_aggregating_service.service.ArticleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RssItemConsumer {

    private final ArticleService articleService;

    //TODO: topic name - to property file (or somewhere else - github level?)
    @KafkaListener(topics = "rss-items", groupId = "rss-aggregator-group")
    public void consume(RssItemDto dto) {
        log.info("Received: {}", dto.getTitle());
        articleService.saveFromDto(dto);
    }
}