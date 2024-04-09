package com.example.kob.demos.controller.chat.setTextEmbedding;

import com.example.kob.demos.service.dataembedding.account.setEmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.kob.demos.pojo.dto.getEmbeddingDTO;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class setEmbeddingServiceController {
    @Autowired
    private setEmbeddingService service;

    @PostMapping("/api/chat/uploadText")
    public Mono<Map<String, String>> setEmbedding(@RequestBody getEmbeddingDTO objectDTO) {
        // 可能要先计算token或者长度，不能太长

        return service.setTextEmbedding(objectDTO);
    }
}
