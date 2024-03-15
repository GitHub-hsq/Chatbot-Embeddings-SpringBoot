package com.example.kob.demos.controller.user.account;

import com.example.kob.demos.pojo.dto.userDTO;
import com.example.kob.demos.service.user.account.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class LoginController {
    @Autowired
    private LoginService loginService;

    @PostMapping("/user/account/token/")
    public Map<String, String> getToken(@RequestBody userDTO user) {
        String username = user.getUsername();
        String password = user.getPassword();
        System.out.println(username+"xxxx"+password);
        return loginService.getToken(username, password);
    }
}
