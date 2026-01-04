package com.example.as_manager.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class AsReceiptDto {

    /**
     * AS 접수 내용
     */
    private Long receiptId;        // 접수번호
    private String customerName;   // 고객명
    private String customerPhone;  // 연락처
    private String symptom;        // 증상
    private String status;         // 상태 (접수, 완료 등)
    private String engineerId;     // 기사 ID
    private String engineerName;   // 기사 이름 (JOIN으로 가져옴)
    private LocalDateTime createdAt; // 접수일
    private LocalDateTime completedAt; // 완료일
    private String actionReport; // 조치 내용

    /**
     * 검색
     */
    private String searchType; // 검색 조건 (name, phone, engineer)
    private String keyword;    // 검색어
    private String startDate;      // 조회 시작일 (YYYY-MM-DD)
    private String endDate;        // 조회 종료일 (YYYY-MM-DD)
    private String searchStatus;   // 상태 (접수, 완료, 보류 등)
    private String searchMaterial; // 사용한 자재명 (예: '밸브' 검색 시 밸브 쓴 내역만)

    /**
     * 리스트 출력용 자재 요약 정보
     * "구동기(1), 밸브(2)" 형태로 저장됨
     */
    private String usedMaterialSummary; // 사용 자재

    /**
     * 상세페이지용 자재 사용 이력
     * (상품명 + 수량)
     */
    private List<UsedLog> usedLogs;
    @Data
    public static class UsedLog {
        private String productName;
        private Integer quantity;
    }
}