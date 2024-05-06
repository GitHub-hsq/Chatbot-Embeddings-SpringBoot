package com.example.kob.demos.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class editDocumentDTO {
    private Long id;
    private String operation;
}
