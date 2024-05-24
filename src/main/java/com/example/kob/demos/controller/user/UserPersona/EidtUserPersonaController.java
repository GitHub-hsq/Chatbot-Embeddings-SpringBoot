package com.example.kob.demos.controller.user.UserPersona;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.kob.demos.mapper.*;
import com.example.kob.demos.pojo.dto.idDTO;
import com.example.kob.demos.pojo.role;
import com.example.kob.demos.pojo.userrole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class EidtUserPersonaController {
    @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private UserRoleMapper userRoleMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private laborembeddingsMapper embeddingsMapper;
    @Autowired
    private ChatHistoryMapper chatHistoryMapper;

    @PostMapping("/api/OrdinaryUserUpgrade")
    Map<String, String> OrdinaryUserUpgrade(@RequestBody idDTO idObject) {
        Map<String, String> result = new HashMap<>();
        try{
            role persona = roleMapper.getPersona("管理员");
            userRoleMapper.update(null, new UpdateWrapper<userrole>()
                    .eq("userid", idObject.getId())
                    .set("roleid", persona.getId()));

            result.put("status", "success");
            result.put("message", "编辑成功");
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/api/OrdinaryUserDemotion")
    Map<String, String> OrdinaryUserDemotion(@RequestBody idDTO idObject) {
        Map<String, String> result = new HashMap<>();
        try{
            role persona = roleMapper.getPersona("普通用户");
            userRoleMapper.update(null, new UpdateWrapper<userrole>()
                    .eq("userid", idObject.getId())
                    .set("roleid", persona.getId()));
            result.put("status", "success");
            result.put("message", "编辑成功");
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/api/DeleteUser")
    Map<String, String> DeleteUser(@RequestBody idDTO idObject) {
        Map<String, String> result = new HashMap<>();
        try{
            userMapper.deleteById(idObject.getId());// 删除用户
            userRoleMapper.deleteUser(idObject.getId());// 删除角色
            embeddingsMapper.deleteUserAllDocuments(idObject.getId());// 删除文档
            chatHistoryMapper.deleteUserAllChatHistory(idObject.getId());// 删除聊天记录

            result.put("status", "success");
            result.put("message", "删除成功");
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
