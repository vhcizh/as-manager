package com.example.as_manager.controller;

import com.example.as_manager.dto.AsProcessDto;
import com.example.as_manager.dto.ProductDto;
import com.example.as_manager.service.AsService;
import com.example.as_manager.dto.AsReceiptDto;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class AsController {

    private final AsService asService;

    // AS 접수 리스트 페이지 이동
    @GetMapping("/as/list")
    public String list(@ModelAttribute AsReceiptDto searchDto, Model model) {
        List<AsReceiptDto> asList = asService.getAsList(searchDto);

        model.addAttribute("list", asList);
        model.addAttribute("search", searchDto);

        return "list";
    }

    // 1. 상세 페이지 이동
    @GetMapping("/as/detail")
    public String detail(@RequestParam Long id, Model model) {
        AsReceiptDto detail = asService.getAsDetail(id); // 서비스에 만드세요!
        List<ProductDto> products = asService.getProductList(); // 부품 목록도 필요함

        model.addAttribute("info", detail);
        model.addAttribute("products", products);

        return "detail";
    }

    @PostMapping("/as/process")
    @ResponseBody
    public String process(@RequestBody AsProcessDto dto) {
        asService.processAs(dto);
        return "ok";
    }

    @PostMapping("/as/excel/download")
    public void downloadExcel(@ModelAttribute AsReceiptDto searchDto,
                              @RequestParam List<String> columns, // 체크된 컬럼 목록
                              HttpServletResponse response) throws IOException {

        // 1. 엑셀 파일 생성 (서비스에게 위임)
        asService.createExcel(searchDto, columns, response);
    }

}