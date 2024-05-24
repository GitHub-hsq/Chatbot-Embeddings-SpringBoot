package com.example.kob.demos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.kob.demos.pojo.chathistory;
import com.example.kob.demos.pojo.dto.deleteChatDTO;
import com.example.kob.demos.pojo.dto.getChatHistorysDTO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ChatHistoryMapper extends BaseMapper<chathistory> {
    @Select("SELECT id,content FROM chathistory WHERE userid = #{userid} ORDER BY datatime ASC")
    List<getChatHistorysDTO> getHistory(Long userid);

    @Delete("DELETE FROM chathistory WHERE userid = #{id} AND datatime < #{datetime}")
    int deleteChatHistory(deleteChatDTO object);

    @Delete("DELETE FROM chathistory WHERE userid = #{id}")
    int deleteUserAllChatHistory(Long id);
}
