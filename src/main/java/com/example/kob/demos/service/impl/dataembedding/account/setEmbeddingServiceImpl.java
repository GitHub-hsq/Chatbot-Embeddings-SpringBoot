package com.example.kob.demos.service.impl.dataembedding.account;

import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.pojo.dto.getEmbeddingDTO;
import com.example.kob.demos.service.dataembedding.account.setEmbeddingService;
import com.example.kob.demos.service.impl.utils.UserDetailsImpl;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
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

    @Autowired
    private UserRoleMapper userRoleMapper;

    private static WebClient webClient = WebClient.builder()
            .baseUrl("https://api.juheai.top")
            .defaultHeader("Accept", "application/json")
            .defaultHeader("Authorization", "Bearer sk-7y2Ojeb7Sm2k3Elq9a787fD32f6b4659BeD6AbFbAb94975c")
            .defaultHeader("Content-Type", "application/json")
            .defaultHeader("x-requested-with", "XMLHttpRequest")
            .build();
    @Override
    public Mono<Map<String, String>> setTextEmbedding(getEmbeddingDTO objectDTO) {
        // 自动从上下文中提取用户信息
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();

        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();
        Long userid = user.getId();// 后续需要根据id进行操作

        String Persona = userRoleMapper.getUserPersona(userid);
        String documentType;
        if(Persona.equals("管理员") || Persona.equals("超级管理员")) {
           // documentType = "管理层公开";
            documentType = "全员公开";
        } else {
            documentType = "私人";
        }

        return webClient.post()
                .uri("/v1/embeddings")
                .bodyValue(objectDTO)
                .retrieve()
                .toEntity(String.class)
                .flatMap(entity -> {
                    HttpStatus statusCode = entity.getStatusCode();
                    String body = entity.getBody();
                    String embeddingArrayAsString = stringToEmbeddingObject(body);
                    embeddingObjectDTO embeddingObject = new embeddingObjectDTO(objectDTO.getInput(), embeddingArrayAsString, userid, documentType);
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
        return  gson.toJson(embeddingArray); // 将 embeddingArray 转换为 String
    }

}
