package com.example.kob.demos.controller.user.account;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.kob.demos.mapper.UserMapper;
import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.pojo.dto.idDTO;
import com.example.kob.demos.pojo.dto.roleManageDTO;
import com.example.kob.demos.pojo.userrole;
import com.example.kob.demos.service.user.account.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ResetPasswordController {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private InfoService infoService;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @PostMapping("/api/ResetUser")
    public Map<String, String> resetUser(@RequestBody idDTO idObject) {
        Map<String, String> userInfo = infoService.getInfo();
        Map<String, String> result = new HashMap<>();
        String userPersona = userRoleMapper.getUserPersona(Long.valueOf(userInfo.get("id")));

        if(userPersona.equals("超级管理员") || userPersona.equals("管理员")) {
            String resetPassword = passwordEncoder.encode("123456");
            userMapper.update(null, new UpdateWrapper<User>()
                    .eq("id", idObject.getId())
                    .set("password", resetPassword));

            result.put("status", "success");
            result.put("message", "重置后的密码为：123456");

            return result;
        } else {
            result.put("status", "error");
            result.put("message", "违法操作");

            return result;
        }
    }
}
