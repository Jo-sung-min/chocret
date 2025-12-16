package com.chocret.chocret_api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 초콜릿 엔티티
 * 초콜릿 상품 정보를 담는 테이블과 매핑되는 엔티티 클래스
 */
@Entity
@Table(name = "chocolate")
@Getter
@Setter
@NoArgsConstructor
public class Chocolate {

    // 초콜릿 고유 ID (자동 증가)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 초콜릿 이름
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    // 초콜릿 가격
    @Column(name = "price", nullable = false)
    private Integer price;

    // 초콜릿 설명
    @Column(name = "description", length = 500)
    private String description;

    // 이미지 URL
    @Column(name = "image_url", length = 255)
    private String imageUrl;

    // 생성자 (이름, 가격)
    public Chocolate(String name, Integer price) {
        this.name = name;
        this.price = price;
    }
}

