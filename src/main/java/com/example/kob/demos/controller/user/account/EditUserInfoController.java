package com.example.kob.demos.controller.user.account;

import com.example.kob.demos.pojo.User;
import com.example.kob.demos.service.impl.user.account.editUserInfoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class EditUserInfoController {
    @Autowired
    private editUserInfoServiceImpl editUserInfoService;

    @PostMapping("/api/user/account/editUserInfo")
    public Map<String, String> getToken(@RequestBody User user) {
        return editUserInfoService.editUserInfo(user);
    }
}
