package com.chocret.chocret_api.service;

import com.chocret.chocret_api.entity.Chocolate;
import com.chocret.chocret_api.repository.ChocolateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 초콜릿 서비스
 * 초콜릿 관련 비즈니스 로직을 처리하는 서비스 클래스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChocolateService {

    private final ChocolateRepository chocolateRepository;

    /**
     * 전체 초콜릿 목록 조회
     * @return 모든 초콜릿 리스트
     */
    public List<Chocolate> getAllChocolates() {
        return chocolateRepository.findAll();
    }

    /**
     * ID로 초콜릿 조회
     * @param id 초콜릿 ID
     * @return 해당 ID의 초콜릿 (없으면 null)
     */
    public Chocolate getChocolateById(Long id) {
        return chocolateRepository.findById(id).orElse(null);
    }

    /**
     * 이름으로 초콜릿 검색
     * @param name 검색할 이름
     * @return 이름에 해당 문자열이 포함된 초콜릿 리스트
     */
    public List<Chocolate> searchByName(String name) {
        return chocolateRepository.findByNameContaining(name);
    }

    /**
     * 가격 범위로 초콜릿 검색
     * @param minPrice 최소 가격
     * @param maxPrice 최대 가격
     * @return 가격 범위에 해당하는 초콜릿 리스트
     */
    public List<Chocolate> searchByPriceRange(Integer minPrice, Integer maxPrice) {
        return chocolateRepository.findByPriceBetween(minPrice, maxPrice);
    }

    /**
     * 가격순 정렬 조회
     * @param ascending true: 오름차순, false: 내림차순
     * @return 정렬된 초콜릿 리스트
     */
    public List<Chocolate> getAllSortedByPrice(boolean ascending) {
        if (ascending) {
            return chocolateRepository.findAllByOrderByPriceAsc();
        }
        return chocolateRepository.findAllByOrderByPriceDesc();
    }

    /**
     * 초콜릿 저장
     * @param chocolate 저장할 초콜릿 엔티티
     * @return 저장된 초콜릿
     */
    @Transactional
    public Chocolate saveChocolate(Chocolate chocolate) {
        return chocolateRepository.save(chocolate);
    }

    /**
     * 초콜릿 삭제
     * @param id 삭제할 초콜릿 ID
     */
    @Transactional
    public void deleteChocolate(Long id) {
        chocolateRepository.deleteById(id);
    }
}

