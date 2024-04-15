package com.example.kob.demos.service.impl.user.account;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.kob.demos.mapper.UserMapper;
import com.example.kob.demos.pojo.User;
import com.example.kob.demos.service.impl.utils.UserDetailsImpl;
import com.example.kob.demos.service.user.account.EditUserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class editUserInfoServiceImpl implements EditUserInfoService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public Map<String, String> editUserInfo(User users) {
        // 根据更新结果构造响应
        Map<String, String> result = new HashMap<>();
        try {
            // 自动从上下文中提取用户信息
            UsernamePasswordAuthenticationToken authenticationToken =
                    (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();

            UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
            User user = loginUser.getUser();


            // 创建更新包装器
            UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
            updateWrapper.eq("id", user.getId()); // 使用用户ID作为更新条件

            // 检查并设置需要更新的字段
            if (users.getUsername() != null && !users.getUsername().isEmpty()) {
                if(!user.getUsername().equals(users.getUsername())) {
                    updateWrapper.set("username", users.getUsername());
                    System.out.println("更新了用户名："+users.getUsername());
                }
            }

            if (users.getPassword() != null && !users.getPassword().isEmpty()) {
                System.out.println("新密码是:"+users.getPassword());
                if(!passwordEncoder.matches(users.getPassword(), user.getPassword())) {
                    String newPassword = passwordEncoder.encode(users.getPassword());
                    updateWrapper.set("password", newPassword);
                    System.out.println("更新了密码："+newPassword);
                }
            }

            if (users.getPhoto() != null && !users.getPhoto().isEmpty()) {
                if(!user.getPhoto().equals(users.getPhoto())) {
                    updateWrapper.set("photo", users.getPhoto());
                    System.out.println("更新了头像："+ users.getPhoto());
                }
            }

            if (users.getSignature() != null && !users.getSignature().isEmpty()) {
                if(!user.getSignature().equals(users.getSignature())) {
                    updateWrapper.set("signature", users.getSignature());
                    System.out.println("更新了签名："+ users.getSignature());
                }
            }

            // 执行更新操作
            int affectedRows = userMapper.update(user, updateWrapper); // 返回受影响的行数

            if (affectedRows > 0) {
                result.put("status", "success");
                result.put("message", "用户信息更新成功");
            } else {
                result.put("status", "error");
                result.put("message", "用户信息更新失败");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
