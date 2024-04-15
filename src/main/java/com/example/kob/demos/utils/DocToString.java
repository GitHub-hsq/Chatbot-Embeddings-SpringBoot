package com.example.kob.demos.utils;

import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.extractor.WordExtractor;
import java.io.File;
import java.io.FileInputStream;

public class DocToString {

    public static String convertDocToString(String filePath) {
        try (FileInputStream fis = new FileInputStream(new File(filePath));
             HWPFDocument document = new HWPFDocument(fis);
             WordExtractor extractor = new WordExtractor(document)) {
            return extractor.getText();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        String filePath = "src/main/java/com/example/kob/demos/uploadFiles/403756e9-edc3-421f-9dfc-4e4b5889d714.doc";
        String docText = convertDocToString(filePath);
        System.out.println(docText);
    }
}

