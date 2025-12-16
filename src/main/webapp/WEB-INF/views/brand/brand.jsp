<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title} - Chocret</title>
    
    <!-- 공통 CSS -->
    <link rel="stylesheet" href="/resources/css/common.css">
    <!-- 브랜드 페이지 CSS -->
    <link rel="stylesheet" href="/resources/css/brand.css">
</head>
<body>
    <!-- 네비게이션 바 -->
    <nav class="navbar">
        <div class="navbar-container">
            <a href="/" class="navbar-brand">🍫 Chocret</a>
            <ul class="navbar-menu">
                <li><a href="/">홈</a></li>
                <li><a href="#">상품목록</a></li>
                <li><a href="/brand">브랜드소개</a></li>
                <li><a href="#">고객센터</a></li>
            </ul>
        </div>
    </nav>
    
    <!-- 히어로 섹션 (브랜드 배너) -->
    <section class="brand-hero">
        <h1>BRAND STORY</h1>
        <p>세계 최고의 프리미엄 초콜릿 브랜드를 만나보세요. 각 브랜드만의 특별한 이야기와 장인정신이 담긴 초콜릿을 소개합니다.</p>
    </section>
    
    <!-- 메인 컨텐츠 -->
    <main class="main-content">
        <!-- 브랜드 목록 섹션 -->
        <section class="brand-section">
            <h2 class="section-title">파트너 브랜드</h2>
            
            <!-- 브랜드 목록이 있을 경우 -->
            <c:if test="${not empty brandList}">
                <div class="brand-grid">
                    <c:forEach var="brand" items="${brandList}">
                        <div class="brand-card">
                            <a href="${brand.link}" class="brand-card-link">
                                <!-- 썸네일 영역 -->
                                <div class="brand-card-thumbnail">
                                    <span class="brand-card-icon">${brand.thumbnail}</span>
                                    <span class="brand-card-name">${brand.name}</span>
                                </div>
                                
                                <!-- 호버 시 올라오는 오버레이 -->
                                <div class="brand-card-overlay">
                                    <h3 class="brand-card-overlay-title">${brand.name}</h3>
                                    <p class="brand-card-description">${brand.description}</p>
                                    <span class="brand-card-btn">자세히 보기 →</span>
                                </div>
                            </a>
                        </div>
                    </c:forEach>
                </div>
            </c:if>
            
            <!-- 브랜드 목록이 없을 경우 -->
            <c:if test="${empty brandList}">
                <div class="empty-state">
                    <div class="empty-state-icon">🏷️</div>
                    <h3>등록된 브랜드가 없습니다</h3>
                    <p>곧 멋진 브랜드들이 등록될 예정입니다!</p>
                </div>
            </c:if>
        </section>
    </main>
    
    <!-- 푸터 -->
    <footer class="footer">
        <p>&copy; 2025 Chocret. All rights reserved.</p>
    </footer>
    
    <!-- 공통 JS -->
    <script src="/resources/js/common.js"></script>
    <!-- 브랜드 페이지 JS -->
    <script src="/resources/js/brand.js"></script>
</body>
</html>

