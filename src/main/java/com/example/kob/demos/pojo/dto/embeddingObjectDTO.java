package com.example.kob.demos.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class embeddingObjectDTO {
    String text;
    String vectorText;
    Long userid;
    String documentType;// 公开还是私密
}
