package com.example.kob.demos.config.consumer;

import com.example.kob.demos.pojo.dto.getEmbeddingDTO;
import com.example.kob.demos.pojo.dto.scoreResultDTO;
import com.example.kob.demos.pojo.dto.embeddingObjectDTO;
import com.example.kob.demos.mapper.laborembeddingsMapper;
import com.example.kob.demos.pojo.dto.openaiRequestDTO;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.example.kob.demos.config.consumer.utils.JwtAuthentication;
import com.example.kob.demos.mapper.UserMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.pojo.laborembeddings;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Component
@ServerEndpoint("/websocket/{token}")  // 注意不要以'/'结尾
public class WebSocketServer {

    private static ConcurrentHashMap<Long, WebSocketServer> users = new ConcurrentHashMap<>();//理解为连接池吧
    private Session session = null;

    private User user;

    private static UserMapper userMapper;// 为什么不直接使用@Autowired,因为这里是多体类，不能直接那样

    private static laborembeddingsMapper laborembeddingMapper;

    @Autowired
    public void setUserMapper(UserMapper userMapper) {
        WebSocketServer.userMapper = userMapper;// 这里手动注入
    }@Autowired

    public void setlaborembeddingMapper(laborembeddingsMapper laborembeddingMapper) {
        WebSocketServer.laborembeddingMapper = laborembeddingMapper;// 这里手动注入
    }



    @OnOpen
    public void onOpen(Session session, @PathParam("token") String token) throws IOException {
        // 建立连接
        this.session = session;
        Long userId = JwtAuthentication.getUserId(token);
        this.user = userMapper.selectById(userId);
        if(this.user != null) {
            users.put(userId, this);
        } else {
            this.session.close();
        }

    }

    @OnClose
    public void onClose() {
        // 关闭链接
        System.out.println("链接已关闭...");
    }

    private void searchOpenAI(JSONArray data, JSONObject config) {
        openaiRequestDTO openaiRequestDto = new openaiRequestDTO();

        openaiRequestDto.setMessages(data);
        openaiRequestDto.setFrequency_penalty(config.getDouble("frequency_penalty"));
        openaiRequestDto.setModel(config.getString("model"));
        openaiRequestDto.setStream(config.getBoolean("stream"));
        openaiRequestDto.setTemperature(config.getDouble("temperature"));
        openaiRequestDto.setTop_p(config.getDouble("top_p"));
        openaiRequestDto.setPresence_penalty(config.getDouble("presence_penalty"));

        // 将数据转化成JSON格式的
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonRequest = null;
        try {
            jsonRequest = objectMapper.writeValueAsString(openaiRequestDto);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        System.out.println("封装好的是:"+jsonRequest);

        WebClient webClient = WebClient.builder()
                .baseUrl("https://api.juheai.top")
                .defaultHeader("Accept", "application/json")
                .defaultHeader("Authorization", "Bearer sk-7y2Ojeb7Sm2k3Elq9a787fD32f6b4659BeD6AbFbAb94975c")
                .defaultHeader("Content-Type", "application/json")
                .defaultHeader("x-requested-with", "XMLHttpRequest")
                .build();

        Flux<String> responseFlux = webClient.post()
                .uri("/v1/chat/completions")
                .accept(MediaType.TEXT_EVENT_STREAM) // 设置接受流式响应
                .bodyValue(openaiRequestDto)
                .retrieve()
                .bodyToFlux(String.class); // 使用Flux来接收流式数据

        // 将数据返回给前端
        responseFlux.subscribe(// 订阅，WebClient 是异步的
                this::sendMessage,
                Throwable::printStackTrace, // 处理错误的情况
                () -> System.out.println("接收结束。。。") // 流完成时的操作
        );
    }

    private void searchEmbeddings(String searchItem) {
        try {
            List<scoreResultDTO> result = WebSocketServer.laborembeddingMapper.vectorDotProduct(searchItem);
            System.out.println("搜索结果:"+result);
            this.sendEmbeddingMessage(result);

        } catch (Exception e) {
            // 处理解析错误
            System.out.println("数据库搜索失败:"+e);
        }
    }

    private void handlerSend(String datas) {// 接收前端传来的信息，并调用接口返回信息给前端

        WebClient webClient = WebClient.builder()
                .baseUrl("https://api.juheai.top")
                .defaultHeader("Accept", "application/json")
                .defaultHeader("Authorization", "Bearer sk-7y2Ojeb7Sm2k3Elq9a787fD32f6b4659BeD6AbFbAb94975c")
                .defaultHeader("Content-Type", "application/json")
                .defaultHeader("x-requested-with", "XMLHttpRequest")
                .build();

        webClient.post()
                .uri("/v1/embeddings")
                .bodyValue(datas)
                .retrieve()
                .toEntity(String.class)
                .subscribe(entity -> {
                    HttpStatus statusCode = entity.getStatusCode();
                    String body = entity.getBody();
                    System.out.println("返回的状态码：" + statusCode);
                    Gson gson = new Gson();
                    JsonObject jsonObject = gson.fromJson(body, JsonObject.class);
                    JsonArray dataArray = jsonObject.getAsJsonArray("data");
                    JsonObject firstDataObject = dataArray.get(0).getAsJsonObject();
                    JsonArray embeddingArray = firstDataObject.getAsJsonArray("embedding");
                    String embeddingArrayAsString = gson.toJson(embeddingArray); // 将 embeddingArray 转换为 String
                    searchEmbeddings(embeddingArrayAsString);
                }, error -> {
                    System.err.println("生成embedding出错: " + error.getMessage());
                });

    }

    @OnMessage
    public void onMessage(String message, Session session) {// 一般把他当做路由
        // 从Client接收消息
        JSONObject data = JSONObject.parseObject(message);
        System.out.println("解析对象后的数据:"+data);
        String requestType = data.getString("type");// 请求的类型
        if("OpenAISend".equals(requestType)) {// 处理ai的请求
            JSONArray dataArray = data.getJSONArray("messages"); // 解析为JSONArray
            JSONObject dataConfig = data.getJSONObject("config"); // 解析为JSONObject
            searchOpenAI(dataArray, dataConfig);
        }

//        if("OpenAISend".equals(requestType)) {// 处理ai的请求
//            String dataString = data.getString("message");
//            String embeddingModel = data.getString("model");
//            JSONObject json = new JSONObject();
//            json.put("input", dataString);
//            json.put("model", embeddingModel);
//
//            String jsonString = json.toString();
//            handlerSend(jsonString);
//        }

    }

    @OnError
    public void onError(Session session, Throwable error) {
        error.printStackTrace();
    }

    public void sendMessage(String message) {
        synchronized (this.session) {// 异步请求，加锁
            try {
                this.session.getBasicRemote().sendText(message);
            }catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void sendEmbeddingMessage(List<scoreResultDTO> message) {
        synchronized (this.session) {// 异步请求，加锁
            try {
                StringBuilder respone = new StringBuilder();
                respone.append("\n");
                for (scoreResultDTO object : message) {
                    respone.append(object.getText()+"\n\n");
                }
                this.session.getBasicRemote().sendText(respone.toString());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
