package com.example.kob.demos.mapper;

import com.example.kob.demos.pojo.dto.*;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.kob.demos.pojo.laborembeddings;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface laborembeddingsMapper extends BaseMapper<laborembeddings> {

    @Insert("insert into laborembeddings (text, vector, userid, documentType) values (#{text}, JSON_ARRAY_PACK(#{vectorText}), #{userid}, #{documentType})")
    int vectorInsertMethod(embeddingObjectDTO object);

    @Select("SELECT text, DOT_PRODUCT(vector, JSON_ARRAY_PACK(#{vectorText})) AS score\n" +
            "FROM (SELECT text, vector FROM laborembeddings WHERE userid = #{userid}) AS filtered\n" +
            "ORDER BY score DESC\n" +
            "LIMIT 3;")
    List<scoreResultDTO> vectorDotProduct(searchEmbeddingObjextDTO objextDTO);

    @Select("SELECT text, DOT_PRODUCT(vector, JSON_ARRAY_PACK(#{vectorText})) AS score\n" +
            "FROM (SELECT text, vector FROM laborembeddings WHERE userid = #{userid} OR documentType = '全员公开' ) AS filtered\n" +
            "ORDER BY score DESC\n" +
            "LIMIT 3;")
    List<scoreResultDTO> vectorDotProduct1(searchEmbeddingObjextDTO objextDTO);

    @Select("SELECT text, DOT_PRODUCT(vector, JSON_ARRAY_PACK(#{vectorText})) AS score\n" +
            "FROM (SELECT text, vector FROM laborembeddings WHERE documentType = '管理层公开' OR documentType = '全员公开' ) AS filtered\n" +
            "ORDER BY score DESC\n" +
            "LIMIT 3;")
    List<scoreResultDTO> vectorDotProduct2(searchEmbeddingObjextDTO objextDTO);

    @Select("SELECT id,text,documentType FROM laborembeddings WHERE userid = #{userid}")
    List<getDocumentsObjectDTO> getDocuments(Long userid);// 普通用户获取文档

//    @Select("SELECT id,text,documentType FROM laborembeddings WHERE documentType = '全员公开' OR documentType = '管理层公开'")
//    List<getDocumentsObjectDTO> getGLDocuments(Long userid);// 管理层获取文档
    @Select("SELECT id, text, documentType " +
            "FROM laborembeddings " +
            "WHERE documentType = '全员公开' OR documentType = '管理层公开' " +
            "ORDER BY CASE documentType " +
            "    WHEN '管理层公开' THEN 1 " +
            "    WHEN '全员公开' THEN 2 " +
            "    ELSE 3 " +
            "END")
    List<getDocumentsObjectDTO> getGLDocuments(Long userid);


    @Delete("<script>" +
            "DELETE FROM laborembeddings " +
            "WHERE userid = #{userid} " +
            "AND id IN " +
            "<foreach item='item' collection='ids' open='(' separator=',' close=')'>" +
            "#{item}" +
            "</foreach>" +
            "</script>")
    int deleteDocuments(deleteDocumentsDTO deleteObject);

    @Delete("<script>" +
            "DELETE FROM laborembeddings " +
            "WHERE (documentType = '全员公开' OR documentType = '管理层公开')" +
            "AND id IN " +
            "<foreach item='item' collection='ids' open='(' separator=',' close=')'>" +
            "#{item}" +
            "</foreach>" +
            "</script>")
    int deleteGLYDocuments(deleteDocumentsDTO deleteObject);

    @Delete("DELETE FROM laborembeddings WHERE userid = #{userid}")
    int deleteUserAllDocuments(Long userid);

}
