package com.example.kob.demos.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Lob;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class laborembeddings {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String text;
    @Lob
    private byte[] vector;
    private Long userid;
    private String documentType;
}
