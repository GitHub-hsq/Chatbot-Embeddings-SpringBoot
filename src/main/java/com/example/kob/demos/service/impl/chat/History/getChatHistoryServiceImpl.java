package com.example.kob.demos.service.impl.chat.History;

import com.example.kob.demos.mapper.ChatHistoryMapper;
import com.example.kob.demos.pojo.dto.chatMessageDTO;
import com.example.kob.demos.pojo.dto.saveHistoryDTO;
import com.google.gson.Gson;
import com.example.kob.demos.pojo.dto.getChatHistorysDTO;
import com.example.kob.demos.service.chat.History.getChatHistoryService;
import com.example.kob.demos.service.user.account.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class getChatHistoryServiceImpl implements getChatHistoryService {
    @Autowired
    private ChatHistoryMapper chatHistoryMapper;
    @Autowired
    private InfoService infoService;
    @Override
    public List<chatMessageDTO> getChatHistory() {
        Map<String, String> userinfo = infoService.getInfo();
        List<getChatHistorysDTO> objects = chatHistoryMapper.getHistory(Long.valueOf(userinfo.get("id")));
        Gson gson = new Gson();
        List<chatMessageDTO> result = new ArrayList<>();
        try {
            // 将JSON字符串反序列化为chatMessageDTO对象
            for(getChatHistorysDTO item: objects) {
                chatMessageDTO message = gson.fromJson(item.getContent(), chatMessageDTO.class);
                result.add(message);
            }
        } catch (Exception e) { // Gson.fromJson 可能抛出的异常取决于具体情况
            e.printStackTrace();
        }
        return result;
    }
}
