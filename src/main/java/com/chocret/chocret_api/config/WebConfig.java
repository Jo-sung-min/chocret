package com.chocret.chocret_api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 웹 MVC 설정 클래스
 * 정적 리소스 경로 등 웹 관련 설정을 담당
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * 정적 리소스 핸들러 설정
     * CSS, JS, 이미지 등의 정적 파일 경로를 매핑
     * @param registry 리소스 핸들러 레지스트리
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // /resources/** 경로로 요청 시 webapp/resources/ 폴더에서 파일 제공
        registry.addResourceHandler("/resources/**")
                .addResourceLocations("/resources/");
    }
}

