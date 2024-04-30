package com.example.kob.demos.controller.chat.History;

import com.example.kob.demos.pojo.dto.chatMessageDTO;
import com.example.kob.demos.pojo.dto.saveHistoryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.kob.demos.service.chat.History.saveChatHistoryService;

import java.util.Map;

@RestController
public class savaChatHistoryController {
    @Autowired
    private saveChatHistoryService service;
    @PostMapping("/api/chat/saveChatHistory")
    public Map<String, String> saveHistory(@RequestBody saveHistoryDTO HistoryLists) {
        return service.saveChatHistory(HistoryLists);
    }
}
