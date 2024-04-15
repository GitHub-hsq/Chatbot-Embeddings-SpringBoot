package com.example.kob.demos.controller.uploadFile;

import com.example.kob.demos.service.dataembedding.account.setEmbeddingService;
import com.example.kob.demos.pojo.dto.getEmbeddingDTO;
import com.example.kob.demos.pojo.dto.uploadFileTypeDTO;
import org.apache.commons.compress.utils.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.extractor.WordExtractor;

import java.io.*;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
public class uploadFileController {
    @Autowired
    private setEmbeddingService service;

    SimpleDateFormat sdf = new SimpleDateFormat("/yyyy/MM/dd/");

    @PostMapping("/api/uploadfile")
    public Mono<Map<String, String>> getToken(HttpServletRequest request) {
        return Mono.fromCallable(() -> {
            Map<String, String> result = new HashMap<>();

            try {
                Part filePart = request.getPart("file");
                System.out.println("The file was read successfully OK");
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                String fileExtension = (fileName.substring(fileName.lastIndexOf(".") + 1)).toLowerCase();
                boolean isAllowedFileType = false;
                String fileText = "";

                switch (fileExtension) {
                    case "md":
                    case "txt":
                        try (InputStream is = filePart.getInputStream()) {
                            byte[] fileContent = IOUtils.toByteArray(is);
                            fileText = new String(fileContent, StandardCharsets.UTF_8);
                            System.out.println("The file was read successfully TXTOK");
                            isAllowedFileType = true;
                        }
                        break;
                    case "doc":
                        try (InputStream is = filePart.getInputStream();
                             HWPFDocument document = new HWPFDocument(is);
                             WordExtractor extractor = new WordExtractor(document)) {
                            fileText = extractor.getText();
                            System.out.println("The file was read successfully DOCOK");
                            isAllowedFileType = true;
                        }
                        break;
                    case "docx":
                        try (InputStream is = filePart.getInputStream();
                             XWPFDocument document = new XWPFDocument(is);
                             XWPFWordExtractor extractor = new XWPFWordExtractor(document)) {
                            fileText = extractor.getText();
                            System.out.println("The file was read successfully DOCXOK");
                            isAllowedFileType = true;
                        }
                        break;
                    case "pdf":
                        try (InputStream is = filePart.getInputStream();
                             PDDocument document = PDDocument.load(is)) {
                            PDFTextStripper stripper = new PDFTextStripper();
                            fileText = stripper.getText(document);
                            System.out.println("The file was read successfully PDFOK");
                            isAllowedFileType = true;
                        }
                        break;
                    default:
                        result.put("status", "error");
                        result.put("message", "不支持的文件类型");
                        return result;
                }

                if (isAllowedFileType) {
                    getEmbeddingDTO obj = new getEmbeddingDTO("text-embedding-3-small", fileText);
                    return service.setTextEmbedding(obj)
                            .map(resultMap -> {
                                System.out.println("获取到的结果：" + resultMap);
                                if ("200 OK".equals(resultMap.get("status"))) {
                                    result.put("status", "success");
                                    result.put("message", "文件处理成功");
                                    result.put("code", resultMap.get("status"));
                                } else {
                                    result.put("status", "error");
                                    result.put("message", "文件处理失败");
                                    result.put("code", resultMap.get("status"));
                                }
                                return result;
                            })
                            .block(); // 等待Mono完成
                }
            } catch (Exception e) {
                result.put("status", "error");
                result.put("message", "文件处理失败: " + e.getMessage());
            }
            return result;
        });
    }

}


//    @PostMapping("/api/uploadfile")
//    public Map<String, String> getToken(HttpServletRequest request) {
//        Map<String, String> result = new HashMap<>();
//
//        try {
//            Part filePart = request.getPart("file");
//            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
//            String fileExtension = (fileName.substring(fileName.lastIndexOf(".") + 1)).toLowerCase();
//            boolean isAllowedFileType = false;
//            String fileText = "";
//
//            switch (fileExtension) {
//                case "md":
//                case "txt":
//                    try (InputStream is = filePart.getInputStream()) {
//                        byte[] fileContent = IOUtils.toByteArray(is);
//                        fileText = new String(fileContent);
//                        isAllowedFileType = true;
//                    }
//                    break;
//                case "doc":
//                    try (InputStream is = filePart.getInputStream();
//                         HWPFDocument document = new HWPFDocument(is);
//                         WordExtractor extractor = new WordExtractor(document)) {
//                         fileText = extractor.getText();
//                         isAllowedFileType = true;
//                    }
//                    break;
//                case "docx":
//                    try (InputStream is = filePart.getInputStream();
//                         XWPFDocument document = new XWPFDocument(is);
//                         XWPFWordExtractor extractor = new XWPFWordExtractor(document)) {
//                         fileText = extractor.getText();
//                         isAllowedFileType = true;
//                    }
//                    break;
//                case "pdf":
//                    try (InputStream is = filePart.getInputStream();
//                         PDDocument document = PDDocument.load(is)) {
//                         PDFTextStripper stripper = new PDFTextStripper();
//                         fileText = stripper.getText(document);
//                         isAllowedFileType = true;
//                    }
//                    break;
//                default:
//                    result.put("status", "error");
//                    result.put("message", "不支持的文件类型");
//                    return result;
//            }
//
//            if (isAllowedFileType) {
//                getEmbeddingDTO obj = new getEmbeddingDTO("text-embedding-3-small",fileText);
//                Mono<Map<String, String>> mono = service.setTextEmbedding(obj);
//                mono.subscribe(resultMap -> {
//                    System.out.println("获取到的结果：" + resultMap);
//                    if( "200".equals(resultMap.get("status")) ) {
//                        result.put("status", "success");
//                        result.put("message", "文件处理成功");
//                        result.put("content", resultMap.get("status"));
//                    } else {
//                        result.put("status", "error");
//                        result.put("message", "文件处理失败");
//                        result.put("content", resultMap.get("status"));
//                    }
//                });
//            }
//        } catch (Exception e) {
//            result.put("status", "error");
//            result.put("message", "文件处理失败: " + e.getMessage());
//        }
//        return result;
//    }
//}
//        try {
//            Part filePart = request.getPart("file"); // 获取上传的文件
            // 检查文件扩展名是否符合枚举定义的类型
//            String fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1);
//            boolean isAllowedFileType = false;
//
//            for (uploadFileTypeDTO fileType : uploadFileTypeDTO.values()) {
//                if (fileType.name().equalsIgnoreCase(fileExtension)) {
//                    isAllowedFileType = true;
//                    break;
//                }
//            }
//
//            if (!isAllowedFileType) {
//                result.put("status", "error");
//                result.put("message", "文件类型不对");
//                return result;
//            }
//            String format = sdf.format(new Date());
//            // 保存文件的文件夹
//           // String realPath = request.getServletContext().getRealPath("/") + format;
//            String realPath = "src/main/java/com/example/kob/demos/uploadFiles";
//
//            File folder = new File(realPath);
//            if (!folder.exists()) {
//                folder.mkdirs();
//            }
//            // 考虑到文件可能会重名
//            String newName = UUID.randomUUID() + "." + fileExtension;
//            // 保存文件
//            filePart.write(new File(folder, newName).getAbsolutePath());
//            result.put("status", "success");
//            result.put("url", new File(folder, newName).getAbsolutePath());
//        } catch (IOException | ServletException e) {
//            result.put("status", "error");
//            result.put("message", e.getMessage());
//            return result;
//        }
//    }
//}
