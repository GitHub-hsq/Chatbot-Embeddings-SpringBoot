package com.example.kob.demos.service.dataembedding.account;

import com.example.kob.demos.pojo.dto.getDocumentsObjectDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface getDocumentsService {
    ResponseEntity<List<getDocumentsObjectDTO>> getDocuments(Long userid);
}
