package com.example.kob.demos.service.dataembedding.account;

import com.example.kob.demos.pojo.dto.deleteDocumentsDTO;

import java.util.Map;

public interface deleteDocumentsService {
    Map<String, String> deleteDocuments(deleteDocumentsDTO deleteObject);

}
