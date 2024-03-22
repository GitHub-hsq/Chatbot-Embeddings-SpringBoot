package com.example.kob.demos.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class getEmbeddingDTO {
    String model;
    String input;
}
