package com.example.kob.demos.service.impl.user.account;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.kob.demos.mapper.RoleMapper;
import com.example.kob.demos.mapper.UserMapper;
import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.pojo.role;
import com.example.kob.demos.pojo.userrole;
import com.example.kob.demos.service.user.account.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RegisterServiceImpl implements RegisterService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Map<String, String> register(String username, String password, String confirmedPassword) {
        Map<String, String> map = new HashMap<>();
        if(username == null) {
            map.put("message", "用户名不能为空");
            return map;
        }

        if(password == null || confirmedPassword == null) {
            map.put("message", "密码不能为空");
            return map;
        }

        username = username.trim();
        if(username.isEmpty()) {
            map.put("message", "用户名不能为空");
            return map;
        }

        if(username.length() > 100) {
            map.put("message", "用户名长度不能大于100");
            return map;
        }

        if(password.isEmpty() || confirmedPassword.isEmpty()) {
            map.put("message", "密码不能为空");
            return map;
        }

        if(password.length() > 100 || confirmedPassword.length() > 100) {
            map.put("message", "密码长度不能大于100");
            return map;
        }

        if(!password.equals(confirmedPassword)) {
            map.put("message", "两次输入的密码不一致");
            return map;
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        List<User> users = userMapper.selectList(queryWrapper);
        if(!users.isEmpty()) {
            map.put("message", "用户名已存在");
            return map;
        }

        String encodedPassword = passwordEncoder.encode(password);
        String photo = "https://picx.zhimg.com/v2-5c1e3043809e42d07844ed024e3af6e8_1440w.jpg?source=32738c0c";

        User user = new User(null, username, encodedPassword, photo,"他/她太懒了，什么也没有写 .");
        userMapper.insert(user);
        User us = userMapper.getUser(username);
        role re = roleMapper.getPersona("普通用户");
        userrole ur = new userrole(re.getId(), us.getId());
        userRoleMapper.insert(ur);
        map.put("message", "success");

        return map;
    }
}
