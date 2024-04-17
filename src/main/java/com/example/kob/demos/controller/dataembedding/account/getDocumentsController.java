package com.example.kob.demos.controller.dataembedding.account;

import com.example.kob.demos.pojo.dto.getDocumentsObjectDTO;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.kob.demos.service.dataembedding.account.getDocumentsService;

import java.util.List;
import java.util.Map;

@RestController
public class getDocumentsController {
    @Autowired
    private getDocumentsService getDocuments;

    @GetMapping("/api/embeddings/getdocuments")
    public ResponseEntity<List<getDocumentsObjectDTO>> getDocument(@RequestParam("userid") Long userId) {
        return getDocuments.getDocuments(userId);
    }
}
