package com.chocret.chocret_api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 브랜드 소개 페이지 컨트롤러
 * 브랜드 관련 화면 요청을 처리하는 컨트롤러
 */
@Controller
@RequestMapping("/brand")
public class BrandController {

    /**
     * 브랜드 소개 페이지 이동
     * URL: http://localhost:8080/brand
     * 브랜드 목록을 조회하여 화면에 전달
     * @param model 뷰에 전달할 데이터를 담는 객체
     * @return brand.jsp 뷰 페이지
     */
    @GetMapping("")
    public String brand(Model model) {
        model.addAttribute("title", "브랜드 소개");
        
        // 브랜드 목록 데이터 (추후 DB 연동 가능)
        List<Map<String, String>> brandList = new ArrayList<>();
        
        // 브랜드 1 - 고디바
        Map<String, String> brand1 = new HashMap<>();
        brand1.put("id", "1");
        brand1.put("name", "GODIVA");
        brand1.put("thumbnail", "🍫");
        brand1.put("description", "1926년 벨기에에서 시작된 프리미엄 초콜릿 브랜드. 최고급 카카오와 장인정신으로 만들어진 럭셔리 초콜릿을 선보입니다.");
        brand1.put("link", "/brand/detail/1");
        brandList.add(brand1);
        
        // 브랜드 2 - 린트
        Map<String, String> brand2 = new HashMap<>();
        brand2.put("id", "2");
        brand2.put("name", "LINDT");
        brand2.put("thumbnail", "🎀");
        brand2.put("description", "1845년 스위스에서 탄생한 초콜릿의 명가. 부드럽고 크리미한 식감의 린도르로 전 세계인의 사랑을 받고 있습니다.");
        brand2.put("link", "/brand/detail/2");
        brandList.add(brand2);
        
        // 브랜드 3 - 페레로
        Map<String, String> brand3 = new HashMap<>();
        brand3.put("id", "3");
        brand3.put("name", "FERRERO");
        brand3.put("thumbnail", "✨");
        brand3.put("description", "이탈리아의 대표 초콜릿 브랜드. 페레로 로쉐, 누텔라 등 혁신적인 제품으로 초콜릿의 새로운 역사를 써가고 있습니다.");
        brand3.put("link", "/brand/detail/3");
        brandList.add(brand3);
        
        // 브랜드 4 - 기라델리
        Map<String, String> brand4 = new HashMap<>();
        brand4.put("id", "4");
        brand4.put("name", "GHIRARDELLI");
        brand4.put("thumbnail", "🏆");
        brand4.put("description", "1852년 샌프란시스코에서 설립된 미국 최고의 프리미엄 초콜릿. 진한 풍미와 깊은 맛으로 사랑받고 있습니다.");
        brand4.put("link", "/brand/detail/4");
        brandList.add(brand4);
        
        // 브랜드 5 - 발로나
        Map<String, String> brand5 = new HashMap<>();
        brand5.put("id", "5");
        brand5.put("name", "VALRHONA");
        brand5.put("thumbnail", "👨‍🍳");
        brand5.put("description", "프랑스 론 계곡의 프리미엄 초콜릿. 세계 최고의 셰프들이 선택하는 쿠버춰 초콜릿의 대명사입니다.");
        brand5.put("link", "/brand/detail/5");
        brandList.add(brand5);
        
        // 브랜드 6 - 로이스
        Map<String, String> brand6 = new HashMap<>();
        brand6.put("id", "6");
        brand6.put("name", "ROYCE'");
        brand6.put("thumbnail", "❄️");
        brand6.put("description", "일본 홋카이도의 생초콜릿 명가. 신선한 생크림과 최상급 카카오로 만든 나마초콜릿으로 유명합니다.");
        brand6.put("link", "/brand/detail/6");
        brandList.add(brand6);
        
        model.addAttribute("brandList", brandList);
        
        return "brand/brand";
    }

    /**
     * 브랜드 상세 페이지 이동
     * URL: http://localhost:8080/brand/detail/{id}
     * @param model 뷰에 전달할 데이터를 담는 객체
     * @return brand/detail.jsp 뷰 페이지
     */
    @GetMapping("/detail/{id}")
    public String brandDetail(@org.springframework.web.bind.annotation.PathVariable("id") String id, Model model) {
        model.addAttribute("title", "브랜드 상세");
        model.addAttribute("brandId", id);
        
        return "brand/detail";
    }
}

