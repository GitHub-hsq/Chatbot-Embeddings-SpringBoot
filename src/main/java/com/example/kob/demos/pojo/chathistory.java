package com.example.kob.demos.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class chathistory {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userid;
    private String content;
    private Date datatime;
}
