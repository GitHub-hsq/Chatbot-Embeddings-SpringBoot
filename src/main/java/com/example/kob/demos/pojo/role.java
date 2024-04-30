package com.example.kob.demos.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class role {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String persona;// 身份：超级管理员、管理员、普通用户
}
