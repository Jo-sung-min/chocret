package com.chocret.chocret_api.controller;

import com.chocret.chocret_api.entity.Chocolate;
import com.chocret.chocret_api.service.ChocolateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * 메인 페이지 컨트롤러
 * 메인 화면 관련 요청을 처리하는 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class MainController {

    // 초콜릿 서비스 주입
    private final ChocolateService chocolateService;

    /**
     * 메인 페이지 이동
     * URL: http://localhost:8080/
     * DB에서 초콜릿 목록을 조회하여 화면에 전달
     * @param model 뷰에 전달할 데이터를 담는 객체
     * @return main.jsp 뷰 페이지
     */
    @GetMapping("/")
    public String main(Model model) {
        // 메인 페이지에 전달할 데이터 설정
        model.addAttribute("title", "Chocret");
        model.addAttribute("message", "Welcome to Chocret!");
        
        // DB에서 초콜릿 목록 조회하여 전달
        List<Chocolate> chocolateList = chocolateService.getAllChocolates();
        model.addAttribute("chocolateList", chocolateList);
        
        return "main";
    }

    /**
     * 인덱스 페이지 이동 (메인 페이지로 리다이렉트)
     * URL: http://localhost:8080/index
     * @return 메인 페이지로 리다이렉트
     */
    @GetMapping("/index")
    public String index() {
        return "redirect:/";
    }
}
