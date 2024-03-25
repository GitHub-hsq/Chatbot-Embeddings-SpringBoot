package com.example.kob.demos.service.dataembedding.account;

import java.util.Map;
import com.example.kob.demos.pojo.dto.getEmbeddingDTO;
import reactor.core.publisher.Mono;

public interface setEmbeddingService {
    Mono<Map<String, String>> setTextEmbedding(getEmbeddingDTO objectDTO);
}
