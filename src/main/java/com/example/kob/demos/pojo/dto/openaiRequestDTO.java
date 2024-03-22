package com.example.kob.demos.pojo.dto;

import com.alibaba.fastjson2.JSONArray;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class openaiRequestDTO {
    private Integer frequency_penalty;// 默认为 0 -2.0 到 2.0 之间的数字。正值根据文本目前的存在频率惩罚新标记,降低模型重复相同行的可能性。
    private JSONArray messages;// 至今为止对话所包含的消息列表。
    private String model;// 要使用的模型的 ID。
    private Integer presence_penalty;// -2.0 和 2.0 之间的数字。正值会根据到目前为止是否出现在文本中来惩罚新标记，从而增加模型谈论新主题的可能性。
    private Boolean stream;// 默认为 false 如果设置,则像在 ChatGPT 中一样会发送部分消息增量。
    private Integer temperature;// 使用什么采样温度，介于 0 和 2 之间。
    private Integer top_p;// 温度采样的方法
}
