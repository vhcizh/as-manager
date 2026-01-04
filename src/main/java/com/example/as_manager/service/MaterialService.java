package com.example.as_manager.service;

import com.example.as_manager.dto.MaterialRecommendDto;
import com.example.as_manager.mapper.MaterialMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialMapper mapper;

    // 자재 추천 리스트
    public List<MaterialRecommendDto> getMaterialRecommend() {
        return mapper.selectMaterialRecommend();
    }
}
