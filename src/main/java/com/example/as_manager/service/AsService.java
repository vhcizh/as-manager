package com.example.as_manager.service;

import com.example.as_manager.dto.*;
import com.example.as_manager.mapper.AsMapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class AsService {

    private final AsMapper mapper;

    // AS 접수 리스트
    public List<AsReceiptDto> getAsList(AsReceiptDto searchDto) {
        return mapper.selectAsList(searchDto);
    }

    // AS 상세정보
    public AsReceiptDto getAsDetail(Long receiptId) {
        // 1. 기본 상세 정보
        AsReceiptDto info = mapper.selectAsDetail(receiptId);
        // 2. 자재 사용 이력
        List<AsReceiptDto.UsedLog> logs = mapper.selectUsedLogs(receiptId);
        info.setUsedLogs(logs);

        return info;
    }

    // 부품 목록
    public List<ProductDto> getProductList() {
        return mapper.selectProductList();
    }

    @Transactional
    public void processAs(AsProcessDto dto) {
        // 1. 기본 정보 업데이트 (상태, 조치내용)
        mapper.updateAsProcess(dto);

        // 2. 자재 등록 (완료 상태이면서 자재 목록이 있을 경우)
        if ("완료".equals(dto.getStatus())
                && dto.getItems() != null
                && !dto.getItems().isEmpty()) {

            for (AsProcessDto.MaterialItem item : dto.getItems()) {
                if (item.getProductId() != null && item.getQuantity() > 0) {
                    // DB 프로시저 호출 (재고 깎기)
                    mapper.useMaterial(dto.getReceiptId(), item.getProductId(), item.getQuantity());
                }
            }
        }
    }

    // 엑셀 생성 및 다운로드
    public void createExcel(AsReceiptDto searchDto, List<String> columns, HttpServletResponse response) throws IOException {

        // 1. 데이터 조회
        List<AsReceiptDto> list = mapper.selectAsListForExcel(searchDto);

        // 2. 엑셀 워크북 생성
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("AS접수내역");

        // 3. 헤더 매핑 (컬럼ID -> 한글명)
        Map<String, String> headerMap = new LinkedHashMap<>();
        headerMap.put("receiptId", "접수번호");
        headerMap.put("createdAt", "접수일시");
        headerMap.put("customerName", "고객명");
        headerMap.put("customerPhone", "연락처");
        headerMap.put("symptom", "증상");
        headerMap.put("status", "상태");
        headerMap.put("engineerName", "담당기사");
        headerMap.put("completedAt", "처리일시");
        headerMap.put("actionReport", "조치내용");
        headerMap.put("usedMaterialSummary", "사용자재");

        // 4. 헤더 행 생성 (선택된 컬럼만!)
        Row headerRow = sheet.createRow(0);
        int colIdx = 0;
        for (String colKey : columns) {
            Cell cell = headerRow.createCell(colIdx++);
            cell.setCellValue(headerMap.getOrDefault(colKey, colKey));

            // 스타일 (회색 배경, 굵은 글씨) - 선택사항
            CellStyle style = workbook.createCellStyle();
            style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cell.setCellStyle(style);
        }

        // 5. 데이터 행 채우기
        int rowIdx = 1;
        for (AsReceiptDto dto : list) {
            Row row = sheet.createRow(rowIdx++);
            colIdx = 0;
            for (String colKey : columns) {
                Cell cell = row.createCell(colIdx++);
                String value = switch (colKey) {
                    case "receiptId" -> String.valueOf(dto.getReceiptId());
                    case "createdAt" -> dto.getCreatedAt().toString();
                    case "customerName" -> dto.getCustomerName();
                    case "customerPhone" -> dto.getCustomerPhone();
                    case "symptom" -> dto.getSymptom();
                    case "status" -> dto.getStatus();
                    case "engineerName" -> dto.getEngineerName();
                    case "completedAt" -> (dto.getCompletedAt() != null) ? dto.getCompletedAt().toString() : "";
                    case "actionReport" -> dto.getActionReport();
                    case "usedMaterialSummary" -> dto.getUsedMaterialSummary();
                    default -> "";
                };

                cell.setCellValue(value);
            }
        }

        // 6. 브라우저로 다운로드 처리
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        String fileName = URLEncoder.encode("AS접수내역_" + java.time.LocalDate.now() + ".xlsx", "UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        workbook.write(response.getOutputStream());
        workbook.close();
    }
}