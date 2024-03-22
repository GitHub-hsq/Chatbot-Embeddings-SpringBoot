package com.example.kob.demos.config.consumer;

import com.example.kob.demos.mapper.laborembeddingsMapper;
import com.example.kob.demos.pojo.dto.openaiRequestDTO;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.example.kob.demos.config.consumer.utils.JwtAuthentication;
import com.example.kob.demos.mapper.UserMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.pojo.laborembeddings;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;

import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.util.concurrent.ConcurrentHashMap;

@Component
@ServerEndpoint("/websocket/{token}")  // 注意不要以'/'结尾
public class WebSocketServer {

    private static ConcurrentHashMap<Integer, WebSocketServer> users = new ConcurrentHashMap<>();//理解为连接池吧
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
        Integer userId = JwtAuthentication.getUserId(token);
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


    private void handlerSend(JSONArray datas, JSONObject config) {// 接收前端传来的信息，并调用接口返回信息给前端
        // 处理数据并发送SSE请求

        openaiRequestDTO openaiRequestDto = new openaiRequestDTO();
        openaiRequestDto.setMessages(datas);
        openaiRequestDto.setFrequency_penalty(config.getInteger("frequency_penalty"));
        openaiRequestDto.setModel(config.getString("model"));
        openaiRequestDto.setStream(config.getBoolean("stream"));
        openaiRequestDto.setTemperature(config.getIntValue("temperature"));
        openaiRequestDto.setTop_p(config.getIntValue("top_p"));
        openaiRequestDto.setPresence_penalty(config.getIntValue("presence_penalty"));

        WebClient webClient = WebClient.builder()
                .baseUrl("https://api.gptacg.com")
                .defaultHeader("Accept", "application/json")
                .defaultHeader("Authorization", "Bearer sk-xelMFSsau8vAx93L26C4Ed9eE74d4f4bBa641bD837101232")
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

    @OnMessage
    public void onMessage(String message, Session session) {// 一般把他当做路由
        // 从Client接收消息
//        JSONObject data = JSONObject.parseObject(message);
//        System.out.println("解析对象后的数据:"+data);
//        String requestType = data.getString("type");// 请求的类型
//        if("OpenAISend".equals(requestType)) {// 处理ai的请求
//            JSONArray dataArray = data.getJSONArray("messages"); // 解析为JSONArray
//            JSONObject dataConfig = data.getJSONObject("config"); // 解析为JSONObject
//            handlerSend(dataArray, dataConfig);
//        }

        try {
            String messages = "[0.025543673, -0.0045089144, -0.0037129552,  0.038643926,  0.042840388, 0.0013125342]";
            // 解析JSON数组字符串为double[]
            ObjectMapper mapper = new ObjectMapper();
            double[] array = mapper.readValue(messages, double[].class);

            // 将double[]转换为byte[]
            ByteBuffer byteBuffer = ByteBuffer.allocate(array.length * Double.BYTES);
            DoubleBuffer doubleBuffer = byteBuffer.asDoubleBuffer();
            doubleBuffer.put(array);
            byte[] bytes = byteBuffer.array();

            laborembeddings embeddingItem = new laborembeddings();

            // 创建MyVectorTable实例并设置vector字段
            embeddingItem.setText("第一条。");
            embeddingItem.setVector(bytes);
            // 保存到数据库
            WebSocketServer.laborembeddingMapper.insert(embeddingItem);

        } catch (Exception e) {
            // 处理解析错误
            System.out.println("出错了:"+e);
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
}
