package com.example.as_manager.dto;

import lombok.Data;

@Data
public class ProductDto {
    private Integer productId;
    private String productName;
    private String category; // 혹시 몰라 카테고리도 넣어둠 (나중에 쓸수도?)
}