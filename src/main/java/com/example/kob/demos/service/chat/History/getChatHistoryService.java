package com.example.kob.demos.service.chat.History;

import com.example.kob.demos.pojo.dto.chatMessageDTO;
import com.example.kob.demos.pojo.dto.getChatHistorysDTO;
import com.example.kob.demos.pojo.dto.saveHistoryDTO;

import java.util.List;

public interface getChatHistoryService {
    List<chatMessageDTO> getChatHistory();
}
