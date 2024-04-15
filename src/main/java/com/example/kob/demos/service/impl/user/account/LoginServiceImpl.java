package com.example.kob.demos.service.impl.user.account;

import com.example.kob.demos.pojo.User;
import com.example.kob.demos.service.impl.utils.UserDetailsImpl;
import com.example.kob.demos.service.user.account.LoginService;
import com.example.kob.demos.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Override
    public Map<String, String> getToken(String username, String password) {
        Map<String, String> map = new HashMap<>();
        try {
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(username, password);
        // 验证账户并自动处理异常
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        // 没有异常则登录成功
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticate.getPrincipal();
        User user = loginUser.getUser();// 将用户取出

        String jwt = JwtUtil.createJWT(user.getId().toString());

        map.put("message", "success");
        map.put("token", jwt);
        } catch (AuthenticationException e) {
            // 登录失败，获取失败原因
            map.put("message", "error");
            map.put("reason", e.getMessage());
        }
        return map;
    }
}
