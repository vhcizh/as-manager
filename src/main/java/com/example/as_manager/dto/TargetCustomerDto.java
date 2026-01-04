package com.example.as_manager.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TargetCustomerDto {
    private String customerName;
    private String customerPhone;
    private String symptom;
    private String productName;   // 교체한 부품명
    private LocalDateTime completedAt; // 처리일
}