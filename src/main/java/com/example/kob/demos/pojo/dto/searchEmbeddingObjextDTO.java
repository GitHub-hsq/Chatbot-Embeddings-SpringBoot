package com.example.kob.demos.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class searchEmbeddingObjextDTO {
    String vectorText;// 检索的内容
    Long userid;// 根据用户id检索对应的资料
}
