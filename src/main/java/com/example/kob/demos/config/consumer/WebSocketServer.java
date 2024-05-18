package com.example.kob.demos.config.consumer;


import com.example.kob.demos.mapper.ChatHistoryMapper;
import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.chathistory;
import com.example.kob.demos.pojo.dto.scoreResultDTO;
import com.example.kob.demos.mapper.laborembeddingsMapper;
import com.example.kob.demos.pojo.dto.openaiRequestDTO;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.example.kob.demos.config.consumer.utils.JwtAuthentication;
import com.example.kob.demos.mapper.UserMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.pojo.dto.searchEmbeddingObjextDTO;
import com.example.kob.demos.service.impl.dataembedding.account.setEmbeddingServiceImpl;

import com.example.kob.demos.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;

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

    private static UserRoleMapper userRoleMapper;

    @Autowired
    public void setUserMapper(UserMapper userMapper) {
        WebSocketServer.userMapper = userMapper;// 这里手动注入
    }
    @Autowired
    public void setlaborembeddingMapper(laborembeddingsMapper laborembeddingMapper) {
        WebSocketServer.laborembeddingMapper = laborembeddingMapper;// 这里手动注入
    }
    @Autowired
    public void setUserRoleMapper(UserRoleMapper userRoleMapper) {
        WebSocketServer.userRoleMapper = userRoleMapper;// 这里手动注入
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

        System.out.println("最后传递的参数是"+openaiRequestDto);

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
                () -> System.out.println("\n")// 流完成时的操作:通知方法存入回答的内容

        );
    }

    private void searchEmbeddings(String question, String searchItem, JSONArray data, JSONObject config, String questions) {
        try {
            String Persona = userRoleMapper.getUserPersona(this.user.getId());
            searchEmbeddingObjextDTO objextDTO = new searchEmbeddingObjextDTO(searchItem, this.user.getId());
           // List<scoreResultDTO> result = WebSocketServer.laborembeddingMapper.vectorDotProduct(objextDTO);
            List<scoreResultDTO> result;
            if(Persona.equals("管理员") || Persona.equals("超级管理员")) {
                // 匹配管理层公开和全员公开的内容
                result = WebSocketServer.laborembeddingMapper.vectorDotProduct2(objextDTO);
            } else {
                // 匹配私人和全员公开的内容
                result = WebSocketServer.laborembeddingMapper.vectorDotProduct1(objextDTO);
            }
            StringBuilder response = new StringBuilder();
            response.append("Use the following articles to answer follow-up questions：\n\n");
            for (scoreResultDTO object : result) {
                response.append("Wikipedia article section: ").append(object.getText()).append("\n\n");
            }
           // response.append("Question：").append(JSONObject.parseObject(question).getString("input"));
            response.append("Question：").append(questions);
           // System.out.println("数据库搜索的内容: \n"+response);
            JSONObject object = new JSONObject();
            object.put("role", "user");
            object.put("content", response);
            data.add(object);// 将合成的内容添加进去后需要把原来的问题删除掉
//            JSONObject object1 = new JSONObject();
//            object1.put("role", "user");
//            object1.put("content", JSONObject.parseObject(question).getString("input") + "\n");
           // data.remove(object1);
            searchOpenAI(data, config);

        } catch (Exception e) {
            // 处理解析错误
            System.out.println("数据库搜索失败:"+e);
        }
    }

    private void handlerEmbeddingData(String datas, JSONArray data, JSONObject config, String question) {// 将数据embedding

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
                    String body = entity.getBody();
                    searchEmbeddings(datas, setEmbeddingServiceImpl.stringToEmbeddingObject(body), data, config, question);// 将问题和embedding的结果发送给它处理
                }, error -> {
                    System.err.println("生成embedding出错: " + error.getMessage());
                });

    }

    @OnMessage
    public void onMessage(String message, Session session) {// 一般把他当做路由
        // 从Client接收消息
        JSONObject data = JSONObject.parseObject(message);
       // System.out.println("解析对象后的数据:"+data);
//        chathistory histryItem = new chathistory(null, user.getId(), data.getString("question"),data.getDate("datatime"));
//        WebSocketServer.chatHistoryMapper.insert(histryItem);
        String requestType = data.getString("type");// 请求的类型
        if("OpenAISend".equals(requestType)) {// 处理ai的请求
            JSONArray dataArray = data.getJSONArray("messages"); // 解析为JSONArray
            JSONObject dataConfig = data.getJSONObject("config"); // 解析为JSONObject
            searchOpenAI(dataArray, dataConfig);
        }

        if("OpenAISendData".equals(requestType)) {// 处理链接数据搜索的请求
            System.out.println("解析对象后的数据:"+data);
            JSONArray dataArray = data.getJSONArray("messages"); // 解析为JSONArray
            JSONObject dataConfig = data.getJSONObject("config"); // 解析为JSONObject

            String question = data.getString("question");
            String questions = data.getString("questions");
            String embeddingModel = data.getString("embeddingModel");

            JSONObject json = new JSONObject();

            json.put("input", questions);// 搜索的内容
            json.put("model", embeddingModel);

            String jsonString = json.toString();
            handlerEmbeddingData(jsonString, dataArray, dataConfig, question);
        }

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
