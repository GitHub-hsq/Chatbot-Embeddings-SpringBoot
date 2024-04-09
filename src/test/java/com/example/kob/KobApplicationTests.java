package com.example.kob;


import com.alibaba.fastjson2.JSONObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.kob.demos.mapper.laborembeddingsMapper;
import com.example.kob.demos.pojo.dto.embeddingObjectDTO;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import com.example.kob.demos.pojo.dto.getEmbeddingDTO;

import java.sql.*;

@SpringBootTest
class KobApplicationTests {

//    @Autowired
//    private laborembeddingsMapper laborembeddingsMappers;
//    @Test
//    void contextLoads() {
////        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
////        String password = passwordEncoder.encode("admin123456");
////        System.out.println("ccccc  "+password);
//
//        // JDBC连接URL
////        String url = "jdbc:singlestore://svc-b8d573fb-d63a-4f3e-8cad-ea253c748b72-dml.aws-oregon-4.svc.singlestore.com:3306/openaidatabase";
////        String username = "admin";
////        String password = "HaHa123456";
////        try {
////            Connection connection = DriverManager.getConnection(url, username, password);
////            Statement stmt = connection.createStatement();
////
////            ResultSet rs = stmt.executeQuery("SELECT NOW()");
////            rs.next();
////            System.out.println(rs.getTimestamp(1));
////        } catch (SQLException e) {
////            e.printStackTrace();
////        }
//
////        getEmbeddingDTO object = new getEmbeddingDTO("text-embedding-3-small", "瓦力机器人");
////        WebClient webClient = WebClient.builder()
////                .baseUrl("https://api.juheai.top")
////                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
////                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer sk-7y2Ojeb7Sm2k3Elq9a787fD32f6b4659BeD6AbFbAb94975c")
////                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
////                .defaultHeader("x-requested-with", "XMLHttpRequest")
////                .build();
////
////        webClient.post()
////                .uri("/v1/embeddings")
////                .bodyValue(object)
////                .exchangeToMono(response -> response.toEntity(String.class))
////                .subscribe(entity -> {
////                    HttpStatus statusCode = entity.getStatusCode();
////                    String body = entity.getBody();
////                    System.out.println("statusCode：" + statusCode);
////                    System.out.println("body：" + body);
////                }, error -> {
////                    System.err.println("There was an error: " + error.getMessage());
////                });
//    }

}
