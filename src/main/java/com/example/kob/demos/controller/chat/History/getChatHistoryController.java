package com.example.kob.demos.controller.chat.History;

import com.example.kob.demos.pojo.dto.chatMessageDTO;
import com.example.kob.demos.pojo.dto.saveHistoryDTO;
import com.example.kob.demos.service.chat.History.getChatHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class getChatHistoryController {
    @Autowired
    private getChatHistoryService service;
    @GetMapping("/api/chat/getHistory")
    List<chatMessageDTO> getHistory() {
        return service.getChatHistory();
    }
}
