package com.example.kob.demos.service.chat.History;

import java.util.Map;
import com.example.kob.demos.pojo.dto.saveHistoryDTO;
public interface saveChatHistoryService {
    Map<String, String> saveChatHistory(saveHistoryDTO HistoryList);
}
