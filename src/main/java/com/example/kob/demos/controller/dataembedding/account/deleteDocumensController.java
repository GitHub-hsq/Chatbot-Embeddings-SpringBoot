package com.example.kob.demos.controller.dataembedding.account;

import com.example.kob.demos.pojo.dto.deleteDocumentsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.kob.demos.service.impl.dataembedding.account.deleteDocumentsServiceImpl;

import java.util.Map;

@RestController
public class deleteDocumensController {
    @Autowired
    private deleteDocumentsServiceImpl deleteDocumentsService;

    @PostMapping("/api/embeddings/deletedocuments")
    Map<String, String> deleteDocuments(@RequestBody deleteDocumentsDTO deleteObject) {
        return deleteDocumentsService.deleteDocuments(deleteObject);
    }
}
