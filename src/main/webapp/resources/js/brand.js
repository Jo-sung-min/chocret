/**
 * brand.js
 * 브랜드 소개 페이지 전용 JavaScript
 */

// DOM 로드 완료 후 실행
document.addEventListener('DOMContentLoaded', function() {
    console.log('Brand Page Loaded');
    
    // 브랜드 페이지 초기화
    initBrandPage();
});

/**
 * 브랜드 페이지 초기화 함수
 */
function initBrandPage() {
    // 브랜드 카드 등장 애니메이션
    initBrandCardAnimation();
    
    // 브랜드 카드 터치 이벤트 (모바일용)
    initTouchEvents();
}

/**
 * 브랜드 카드 등장 애니메이션
 * 스크롤 시 카드가 순차적으로 나타나는 효과
 */
function initBrandCardAnimation() {
    const cards = document.querySelectorAll('.brand-card');
    
    if (cards.length === 0) return;
    
    // Intersection Observer로 뷰포트 진입 감지
    const observer = new IntersectionObserver((entries) => {
        entries.forEach((entry, index) => {
            if (entry.isIntersecting) {
                // 순차적 애니메이션을 위한 딜레이
                const delay = Array.from(cards).indexOf(entry.target) * 150;
                
                setTimeout(() => {
                    entry.target.style.opacity = '1';
                    entry.target.style.transform = 'translateY(0)';
                }, delay);
                
                observer.unobserve(entry.target);
            }
        });
    }, {
        threshold: 0.1
    });
    
    // 초기 스타일 설정 및 관찰 시작
    cards.forEach(card => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(50px)';
        card.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
        observer.observe(card);
    });
}

/**
 * 모바일 터치 이벤트 처리
 * 모바일에서 호버 효과를 터치로 대체
 */
function initTouchEvents() {
    const cards = document.querySelectorAll('.brand-card');
    
    // 터치 디바이스 감지
    const isTouchDevice = 'ontouchstart' in window || navigator.maxTouchPoints > 0;
    
    if (!isTouchDevice) return;
    
    cards.forEach(card => {
        let isActive = false;
        
        card.addEventListener('touchstart', function(e) {
            if (!isActive) {
                // 다른 카드의 활성 상태 제거
                cards.forEach(c => {
                    c.classList.remove('touch-active');
                });
                
                // 현재 카드 활성화
                this.classList.add('touch-active');
                isActive = true;
                
                // 첫 터치는 호버 효과만 보여주고 링크 이동 방지
                e.preventDefault();
            }
        });
        
        // 외부 터치 시 활성 상태 제거
        document.addEventListener('touchstart', function(e) {
            if (!card.contains(e.target)) {
                card.classList.remove('touch-active');
                isActive = false;
            }
        });
    });
    
    // 터치 활성화 스타일 추가
    const style = document.createElement('style');
    style.textContent = `
        .brand-card.touch-active .brand-card-thumbnail {
            filter: brightness(0.7);
        }
        .brand-card.touch-active .brand-card-icon {
            transform: scale(1.1);
        }
        .brand-card.touch-active .brand-card-overlay {
            transform: translateY(0);
        }
        .brand-card.touch-active .brand-card-overlay-title,
        .brand-card.touch-active .brand-card-description,
        .brand-card.touch-active .brand-card-btn {
            opacity: 1;
            transform: translateY(0);
        }
    `;
    document.head.appendChild(style);
}

/**
 * 브랜드 카드 클릭 로깅
 * @param {string} brandName - 브랜드 이름
 */
function logBrandClick(brandName) {
    console.log(`Brand clicked: ${brandName}`);
}

