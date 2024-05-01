package com.example.kob.demos.service.impl.user.account;

import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.service.impl.utils.UserDetailsImpl;
import com.example.kob.demos.service.user.account.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class InfoServiceImpl implements InfoService {
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Override
    public Map<String, String> getInfo() {
        // 自动从上下文中提取用户信息
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();

        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();
        map.put("message", "success");
        map.put("id", user.getId().toString());
        map.put("username", user.getUsername());
        map.put("photo", user.getPhoto());
        map.put("signature", user.getSignature());
        String persona = userRoleMapper.getUserPersona(user.getId());
        map.put("persona", persona);

        return map;
    }
}
