package com.example.kob.demos.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class scoreResultDTO {
    String text;//结果
    Double score;// 得分
}
