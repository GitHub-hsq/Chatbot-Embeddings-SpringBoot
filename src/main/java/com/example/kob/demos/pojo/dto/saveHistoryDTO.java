package com.example.kob.demos.pojo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class saveHistoryDTO {
    // 定义的变量首字母必须小写，否则会失败，原因不详
    private List<chatMessageDTO> chatList;


}
