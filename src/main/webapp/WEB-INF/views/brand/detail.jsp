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
    
    <style>
        .detail-container {
            max-width: 800px;
            margin: 50px auto;
            background: white;
            border-radius: 20px;
            padding: 50px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        }
        
        .detail-header {
            text-align: center;
            margin-bottom: 40px;
            padding-bottom: 30px;
            border-bottom: 2px solid #f0e0c0;
        }
        
        .detail-icon {
            font-size: 6rem;
            margin-bottom: 20px;
        }
        
        .detail-title {
            font-size: 2.5rem;
            color: #4a2c2a;
            letter-spacing: 3px;
        }
        
        .detail-content {
            line-height: 2;
            color: #555;
            font-size: 1.1rem;
        }
        
        .back-btn {
            display: inline-block;
            margin-top: 30px;
            padding: 12px 30px;
            background: linear-gradient(135deg, #8B4513, #D2691E);
            color: white;
            border-radius: 25px;
            text-decoration: none;
            transition: all 0.3s;
        }
        
        .back-btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 5px 20px rgba(139, 69, 19, 0.4);
        }
    </style>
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
    
    <!-- 메인 컨텐츠 -->
    <main class="main-content">
        <div class="detail-container">
            <div class="detail-header">
                <div class="detail-icon">🍫</div>
                <h1 class="detail-title">브랜드 상세 페이지</h1>
            </div>
            
            <div class="detail-content">
                <p>브랜드 ID: ${brandId}</p>
                <p>이 페이지는 브랜드 상세 정보를 표시하는 페이지입니다.</p>
                <p>추후 DB 연동을 통해 실제 브랜드 정보가 표시됩니다.</p>
            </div>
            
            <div class="text-center">
                <a href="/brand" class="back-btn">← 브랜드 목록으로</a>
            </div>
        </div>
    </main>
    
    <!-- 푸터 -->
    <footer class="footer">
        <p>&copy; 2025 Chocret. All rights reserved.</p>
    </footer>
    
    <!-- 공통 JS -->
    <script src="/resources/js/common.js"></script>
</body>
</html>

