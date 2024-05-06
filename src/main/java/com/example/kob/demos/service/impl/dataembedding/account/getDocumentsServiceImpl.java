package com.example.kob.demos.service.impl.dataembedding.account;

import com.example.kob.demos.mapper.UserRoleMapper;
import com.example.kob.demos.pojo.dto.getDocumentsObjectDTO;
import com.example.kob.demos.service.dataembedding.account.getDocumentsService;
import com.example.kob.demos.service.user.account.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.kob.demos.mapper.laborembeddingsMapper;

import java.util.List;
import java.util.Map;

@Service
public class getDocumentsServiceImpl implements getDocumentsService {
    @Autowired
    laborembeddingsMapper embeddingObject;
    @Autowired
    InfoService getinfo;

    @Autowired
    private UserRoleMapper userRoleMapper;
    @Override
    public ResponseEntity<List<getDocumentsObjectDTO>> getDocuments() {
        try {
            Map<String, String> userInfo = getinfo.getInfo();
            // 这样返回更符合标准
            String Persona = userRoleMapper.getUserPersona(Long.valueOf(userInfo.get("id")));
            List<getDocumentsObjectDTO> documents;
            if(Persona.equals("普通用户")) {
                documents = embeddingObject.getDocuments(Long.valueOf(userInfo.get("id")));
            } else {// 管理层可以拿到其他管理员上传的文档
                documents = embeddingObject.getGLDocuments(Long.valueOf(userInfo.get("id")));
            }

            if (documents != null && !documents.isEmpty()) {
                return ResponseEntity.ok(documents);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
