package com.example.kob.demos.service.user.account;

import com.example.kob.demos.pojo.dto.getChatHistorysDTO;

import java.util.List;

public interface ChatHistoryService {
    List<getChatHistorysDTO> getChatHistory();
}
