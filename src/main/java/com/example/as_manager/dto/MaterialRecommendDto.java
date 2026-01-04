package com.example.as_manager.dto;

import lombok.Data;

@Data
public class MaterialRecommendDto {
    private Integer productId;
    private String productName;
    private Integer stockCnt;        // 현재 재고
    private Double avgMonthUsage;    // 3개월 월 평균 사용량
    private Double stockCoverage;    // 재고 보유 가능 개월수 (재고 / 평균)
    private String status;           // 상태 (발주급구, 재고부족, 양호)
}