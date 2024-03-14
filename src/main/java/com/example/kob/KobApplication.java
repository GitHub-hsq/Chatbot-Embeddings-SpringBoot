package com.example.kob;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.kob.demos.mapper") // 这样就不用每个mapper接口都写注解@Mapper了
public class KobApplication {

    public static void main(String[] args) {
        SpringApplication.run(KobApplication.class, args);
    }

}
