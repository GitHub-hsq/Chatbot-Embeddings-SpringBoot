package com.example.kob.demos.mapper;

import com.example.kob.demos.pojo.dto.scoreResultDTO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.kob.demos.pojo.laborembeddings;
import org.apache.ibatis.annotations.Insert;
import com.example.kob.demos.pojo.dto.embeddingObjectDTO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface laborembeddingsMapper extends BaseMapper<laborembeddings> {

    @Insert("insert into laborembeddings (text, vector) values (#{text}, JSON_ARRAY_PACK(#{vectorText}))")
    int vectorInsertMethod(embeddingObjectDTO object);

    @Select("SELECT text, DOT_PRODUCT(vector, JSON_ARRAY_PACK(#{vectorText})) AS score\n" +
            "FROM laborembeddings\n" +
            "ORDER BY score DESC\n" +
            "LIMIT 3;")
    List<scoreResultDTO> vectorDotProduct(String vectorText);
}
