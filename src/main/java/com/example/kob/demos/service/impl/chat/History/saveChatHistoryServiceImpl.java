package com.example.kob.demos.service.impl.chat.History;

import com.alibaba.fastjson2.JSONObject;
import com.example.kob.demos.mapper.ChatHistoryMapper;
import com.example.kob.demos.pojo.chathistory;
import com.example.kob.demos.pojo.dto.chatMessageDTO;
import com.example.kob.demos.pojo.dto.saveHistoryDTO;
import com.example.kob.demos.service.chat.History.saveChatHistoryService;
import com.example.kob.demos.service.user.account.InfoService;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

@Service
public class saveChatHistoryServiceImpl implements saveChatHistoryService {
    @Autowired
    private InfoService getinfo;
    @Autowired
    private ChatHistoryMapper chatHistoryMapper;
    @Override
    public Map<String, String> saveChatHistory(saveHistoryDTO HistoryList) {
        Map<String, String> userInfo = getinfo.getInfo();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Gson gson = new Gson(); // 创建Gson实例
        for (chatMessageDTO item : HistoryList.getChatList()) {
            try {
                Date datetime = dateFormat.parse(item.getDatetime());
                String messageToStore = gson.toJson(item); // 将对象转换成JSON字符串
                chathistory historyObject = new chathistory(
                        null,
                        Long.valueOf(userInfo.get("id")),
                        messageToStore,
                        datetime
                );
                chatHistoryMapper.insert(historyObject);
            } catch (ParseException e) {
                e.printStackTrace();
                // 处理日期字符串转换异常
            }
        }
        return null;
    }
}
