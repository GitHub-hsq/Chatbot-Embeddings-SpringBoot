package com.example.kob.demos.controller.chat.History;

import com.example.kob.demos.mapper.ChatHistoryMapper;
import com.example.kob.demos.pojo.dto.deleteChatDTO;
import com.example.kob.demos.service.user.account.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class deleteChatHistoryController {
    @Autowired
    private ChatHistoryMapper chatHistoryMapper;
    @Autowired
    private InfoService infoService;

    @PostMapping("/api/chat/deleteChatHistory")
    Map<String, String> deleteChat(@RequestBody deleteChatDTO object) {
        Map<String, String> result = new HashMap<>();
        try {
            Map<String, String> user = infoService.getInfo();
            object.setId(Long.valueOf(user.get("id")));
            chatHistoryMapper.deleteChatHistory(object);
            result.put("status", "success");
            result.put("message", "清除成功");
            return result;
        } catch (NumberFormatException e) {
            result.put("status", "error");
            result.put("message", "系统错误");
            return result;
        }
    }
}
