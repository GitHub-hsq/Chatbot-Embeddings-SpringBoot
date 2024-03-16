package com.example.kob.demos.pojo.dto;

import lombok.Data;

@Data
public class userDTO {
    private String username;
    private String password;
    private String confirmedPassword;
    private String photo;
}
