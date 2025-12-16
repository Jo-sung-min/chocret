<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title} - 프리미엄 초콜릿</title>
    
    <!-- 공통 CSS -->
    <link rel="stylesheet" href="/resources/css/common.css">
    <!-- 메인 페이지 CSS -->
    <link rel="stylesheet" href="/resources/css/main.css">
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
    
    <!-- 히어로 섹션 (메인 배너) -->
    <section class="hero-section">
        <h1>${title}</h1>
        <p>${message}</p>
    </section>
    
    <!-- 메인 컨텐츠 -->
    <main class="main-content">
        <!-- 초콜릿 목록 섹션 -->
        <section class="chocolate-section">
            <h2 class="section-title">🍫 초콜릿 컬렉션</h2>
            
            <!-- 초콜릿 목록이 있을 경우 -->
            <c:if test="${not empty chocolateList}">
                <div class="chocolate-grid">
                    <c:forEach var="chocolate" items="${chocolateList}">
                        <div class="chocolate-card" data-id="${chocolate.id}">
                            <div class="chocolate-card-image">
                                🍫
                            </div>
                            <div class="chocolate-card-body">
                                <h3 class="chocolate-card-name">${chocolate.name}</h3>
                                <p class="chocolate-card-price">${chocolate.price}</p>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:if>
            
            <!-- 초콜릿 목록이 없을 경우 -->
            <c:if test="${empty chocolateList}">
                <div class="empty-state">
                    <div class="empty-state-icon">🍫</div>
                    <h3>등록된 초콜릿이 없습니다</h3>
                    <p>곧 맛있는 초콜릿이 등록될 예정입니다!</p>
                </div>
            </c:if>
        </section>
        
        <!-- 정보 박스 -->
        <div class="info-box">
            <h3>🚀 Chocret 시스템 정보</h3>
            <p>Spring Boot MVC + JSP 구성 완료</p>
            <p>MySQL Database 연결됨 | JPA/Hibernate 활성화</p>
        </div>
    </main>
    
    <!-- 푸터 -->
    <footer class="footer">
        <p>&copy; 2025 Chocret. All rights reserved.</p>
    </footer>
    
    <!-- 공통 JS -->
    <script src="/resources/js/common.js"></script>
    <!-- 메인 페이지 JS -->
    <script src="/resources/js/main.js"></script>
</body>
</html>
