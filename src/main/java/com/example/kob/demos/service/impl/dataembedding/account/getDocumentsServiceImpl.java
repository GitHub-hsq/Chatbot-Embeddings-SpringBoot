package com.example.kob.demos.service.impl.dataembedding.account;

import com.example.kob.demos.pojo.dto.getDocumentsObjectDTO;
import com.example.kob.demos.service.dataembedding.account.getDocumentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.kob.demos.mapper.laborembeddingsMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class getDocumentsServiceImpl implements getDocumentsService {
    @Autowired
    laborembeddingsMapper embeddingObject;
    @Override
    public ResponseEntity<List<getDocumentsObjectDTO>> getDocuments(Long userid) {
        try {
            // 这样返回更符合标准
            List<getDocumentsObjectDTO> documents = embeddingObject.getDocuments(userid);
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
