package com.example.kob.demos.config.consumer.utils;

import com.example.kob.demos.utils.JwtUtil;
import io.jsonwebtoken.Claims;

public class JwtAuthentication {
    public static Integer getUserId(String token) {
        int userId = -1;// 表示没有这个token的用户
        try{
            Claims claims = JwtUtil.parseJWT(token);
            userId = Integer.parseInt(claims.getSubject());
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
        return userId;
    }
}
