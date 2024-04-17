package com.example.kob.demos.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class deleteDocumentsDTO {
    Long userid;// 哪个用户的文档
    List<Long> ids;// 需要删除哪些文档
}
