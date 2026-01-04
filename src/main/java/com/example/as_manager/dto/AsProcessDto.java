package com.example.as_manager.dto;

import lombok.Data;
import java.util.List;

@Data
public class AsProcessDto {
    private Long receiptId;             // 접수 번호
    private String status;              // 변경할 상태 (접수, 보류, 취소, 완료)
    private String actionReport;        // 조치 내용 (사유)

    // 자재 목록 (완료일 때만 사용, 없으면 null)
    private List<MaterialItem> items;

    @Data
    public static class MaterialItem {
        private Integer productId;
        private Integer quantity;
    }
}