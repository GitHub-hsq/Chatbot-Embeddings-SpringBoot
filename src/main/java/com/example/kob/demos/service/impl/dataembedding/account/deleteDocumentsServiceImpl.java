package com.example.kob.demos.service.impl.dataembedding.account;

import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.dto.deleteDocumentsDTO;
import com.example.kob.demos.service.dataembedding.account.deleteDocumentsService;
import com.example.kob.demos.service.user.account.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.kob.demos.mapper.laborembeddingsMapper;

import java.util.HashMap;
import java.util.Map;

@Service
public class deleteDocumentsServiceImpl implements deleteDocumentsService {
    @Autowired
    private laborembeddingsMapper embeddingsMapper;
    @Autowired
    InfoService getinfo;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    public Map<String, String> deleteDocuments(deleteDocumentsDTO deleteObject) {
        Map<String, String> result = new HashMap<>();
        try{
            Map<String, String> userInfo = getinfo.getInfo();
            String Persona = userRoleMapper.getUserPersona(Long.valueOf(userInfo.get("id")));
            deleteObject.setUserid(Long.valueOf(userInfo.get("id")));
            if (Persona.equals("管理员") || Persona.equals("超级管理员")) {
                embeddingsMapper.deleteGLYDocuments(deleteObject);
            } else {
                embeddingsMapper.deleteDocuments(deleteObject);
            }

            result.put("status", "success");
            result.put("message", "删除成功");
            return result;
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "操作失败");
            return result;
        }
    }
}
