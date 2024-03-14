package com.example.kob.demos.controller.user;

import com.example.kob.demos.mapper.UserMapper;
import com.example.kob.demos.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    UserMapper userMapper;

    @GetMapping("/user/all")
    public List<User> getAll() {
        return userMapper.selectList(null);
    }

    @GetMapping("/user/add/{userId}/{userName}/{password}")
    public String addUser(
            @PathVariable int userId,
            @PathVariable String userName,
            @PathVariable String password
    ) {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encodePassword = passwordEncoder.encode(password);
        User user = new User(userId, userName, encodePassword, "xxxxxx");
        userMapper.insert(user);
        return "添加成功！";
    }

}
