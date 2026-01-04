package com.example.as_manager.mapper;

import com.example.as_manager.dto.MaterialRecommendDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MaterialMapper {

    // 자재 구매 추천 리스트 조회
    List<MaterialRecommendDto> selectMaterialRecommend();

}
