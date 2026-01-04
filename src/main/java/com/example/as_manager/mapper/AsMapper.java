package com.example.as_manager.mapper;

import com.example.as_manager.dto.*;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface AsMapper {
    // AS 목록 조회
    List<AsReceiptDto> selectAsList(AsReceiptDto searchDto);

    // 엑셀용 전체 데이터 조회 쿼리 (limit 없음)
    List<AsReceiptDto> selectAsListForExcel(AsReceiptDto searchDto);

    // 상세 정보 조회
    AsReceiptDto selectAsDetail(Long receiptId);
    List<AsReceiptDto.UsedLog> selectUsedLogs(Long receiptId);

    // AS 처리
    void updateAsProcess(AsProcessDto dto);

    // 부품 목록 조회 (드롭다운용)
    List<ProductDto> selectProductList();

    // 자재 사용 처리 (1건)
    void useMaterial(Long receiptId, Integer productId, Integer quantity);

}