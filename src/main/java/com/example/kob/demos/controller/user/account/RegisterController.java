package com.example.kob.demos.controller.user.account;

import com.example.kob.demos.service.user.account.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.kob.demos.pojo.dto.userDTO;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RegisterController {
    @Autowired
    private RegisterService registerService;

    @PostMapping("/api/user/account/register/")
    public Map<String, String> register(@RequestBody userDTO user) {
        String username = user.getUsername();
        String password = user.getPassword();
        String confirmedPassword = user.getConfirmedPassword();

        return registerService.register(username, password, confirmedPassword);
    }
}
