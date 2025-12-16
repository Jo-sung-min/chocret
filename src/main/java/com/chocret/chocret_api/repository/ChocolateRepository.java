package com.chocret.chocret_api.repository;

import com.chocret.chocret_api.entity.Chocolate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 초콜릿 Repository
 * 초콜릿 테이블에 대한 데이터베이스 접근을 담당하는 인터페이스
 */
@Repository
public interface ChocolateRepository extends JpaRepository<Chocolate, Long> {

    // 이름으로 초콜릿 검색
    List<Chocolate> findByNameContaining(String name);

    // 가격 범위로 초콜릿 검색
    List<Chocolate> findByPriceBetween(Integer minPrice, Integer maxPrice);

    // 가격 오름차순 정렬 조회
    List<Chocolate> findAllByOrderByPriceAsc();

    // 가격 내림차순 정렬 조회
    List<Chocolate> findAllByOrderByPriceDesc();
}

