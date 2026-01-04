package com.example.as_manager.controller;

import com.example.as_manager.dto.MaterialRecommendDto;
import com.example.as_manager.service.MaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService service;

    // 자재 구매 추천 페이지 이동
    @GetMapping("/material/recommend")
    public String recommend(Model model) {
        List<MaterialRecommendDto> list = service.getMaterialRecommend();
        model.addAttribute("list", list);
        return "recommend";
    }
}
