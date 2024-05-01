package com.example.kob.demos.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class roleManageDTO {
    private Long userid;
    private String username;
    private String persona;// 身份

}
