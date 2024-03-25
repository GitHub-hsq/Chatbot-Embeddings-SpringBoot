package com.example.kob.demos.service.impl.dataembedding.account;

import com.example.kob.demos.pojo.dto.getEmbeddingDTO;
import com.example.kob.demos.service.dataembedding.account.setEmbeddingService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.kob.demos.mapper.laborembeddingsMapper;
import com.example.kob.demos.pojo.dto.embeddingObjectDTO;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
public class setEmbeddingServiceImpl implements setEmbeddingService {
    @Autowired
    private laborembeddingsMapper embeddingsMapper;

    private static WebClient webClient = WebClient.builder()
            .baseUrl("https://api.juheai.top")
            .defaultHeader("Accept", "application/json")
            .defaultHeader("Authorization", "Bearer sk-7y2Ojeb7Sm2k3Elq9a787fD32f6b4659BeD6AbFbAb94975c")
            .defaultHeader("Content-Type", "application/json")
            .defaultHeader("x-requested-with", "XMLHttpRequest")
            .build();
    @Override
//    public Map<String, String> setTextEmbedding(getEmbeddingDTO objectDTO) {
//        Map<String, String> result = new HashMap<>();
//        webClient.post()
//                .uri("/v1/embeddings")
//                .bodyValue(objectDTO)
//                .retrieve()
//                .toEntity(String.class)
//                .subscribe(entity -> {
//                    HttpStatus statusCode = entity.getStatusCode();
//                    String body = entity.getBody();
//                    System.out.println("返回的状态码：" + statusCode);
//                    Gson gson = new Gson();
//                    JsonObject jsonObject = gson.fromJson(body, JsonObject.class);
//                    JsonArray dataArray = jsonObject.getAsJsonArray("data");
//                    JsonObject firstDataObject = dataArray.get(0).getAsJsonObject();
//                    JsonArray embeddingArray = firstDataObject.getAsJsonArray("embedding");
//                    String embeddingArrayAsString = gson.toJson(embeddingArray); // 将 embeddingArray 转换为 String
//                    embeddingObjectDTO embeddingObject = new embeddingObjectDTO(objectDTO.getInput(), embeddingArrayAsString);
//                    embeddingsMapper.vectorInsertMethod(embeddingObject);
//                    result.put("message", embeddingArrayAsString);
//                    result.put("status", statusCode.toString());
//                }, error -> {
//                    result.put("message", "请求embedding失败！");
//                    result.put("status", "error");
//                    System.err.println("生成embedding出错: " + error.getMessage());
//                });
//        return result;
//    }
    public Mono<Map<String, String>> setTextEmbedding(getEmbeddingDTO objectDTO) {
        return webClient.post()
                .uri("/v1/embeddings")
                .bodyValue(objectDTO)
                .retrieve()
                .toEntity(String.class)
                .flatMap(entity -> {
                    HttpStatus statusCode = entity.getStatusCode();
                    String body = entity.getBody();
                    String embeddingArrayAsString = stringToEmbeddingObject(body);
                    embeddingObjectDTO embeddingObject = new embeddingObjectDTO(objectDTO.getInput(), embeddingArrayAsString);
                    embeddingsMapper.vectorInsertMethod(embeddingObject);
                    Map<String, String> result = new HashMap<>();
                    result.put("message", embeddingArrayAsString);
                    result.put("status", statusCode.toString());
                    return Mono.just(result);
                })
                .onErrorResume(error -> {
                    Map<String, String> result = new HashMap<>();
                    result.put("message", "请求embedding失败！");
                    result.put("status", "error");
                    System.err.println("生成embedding出错: " + error.getMessage());
                    return Mono.just(result);
                });
    }

    public static String stringToEmbeddingObject(String body) {
        Gson gson = new Gson();
        JsonObject jsonObject = gson.fromJson(body, JsonObject.class);
        JsonArray dataArray = jsonObject.getAsJsonArray("data");
        JsonObject firstDataObject = dataArray.get(0).getAsJsonObject();
        JsonArray embeddingArray = firstDataObject.getAsJsonArray("embedding");
        String embeddingArrayAsString = gson.toJson(embeddingArray); // 将 embeddingArray 转换为 String
        return embeddingArrayAsString;
    }

}
