/**
 * main.js
 * 메인 페이지 전용 JavaScript
 */

// DOM 로드 완료 후 실행
document.addEventListener('DOMContentLoaded', function() {
    console.log('Main Page Loaded');
    
    // 메인 페이지 초기화
    initMainPage();
});

/**
 * 메인 페이지 초기화 함수
 */
function initMainPage() {
    // 초콜릿 카드 애니메이션 초기화
    initCardAnimation();
    
    // 초콜릿 카드 클릭 이벤트
    initCardClickEvent();
}

/**
 * 초콜릿 카드 등장 애니메이션
 * 스크롤 시 카드가 순차적으로 나타나는 효과
 */
function initCardAnimation() {
    const cards = document.querySelectorAll('.chocolate-card');
    
    if (cards.length === 0) return;
    
    // Intersection Observer로 뷰포트 진입 감지
    const observer = new IntersectionObserver((entries) => {
        entries.forEach((entry, index) => {
            if (entry.isIntersecting) {
                // 순차적 애니메이션을 위한 딜레이
                setTimeout(() => {
                    entry.target.style.opacity = '1';
                    entry.target.style.transform = 'translateY(0)';
                }, index * 100);
                
                observer.unobserve(entry.target);
            }
        });
    }, {
        threshold: 0.1
    });
    
    // 초기 스타일 설정 및 관찰 시작
    cards.forEach(card => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(30px)';
        card.style.transition = 'opacity 0.5s ease, transform 0.5s ease';
        observer.observe(card);
    });
}

/**
 * 초콜릿 카드 클릭 이벤트
 * 카드 클릭 시 상세 페이지로 이동 (추후 구현)
 */
function initCardClickEvent() {
    const cards = document.querySelectorAll('.chocolate-card');
    
    cards.forEach(card => {
        card.addEventListener('click', function() {
            const chocolateId = this.dataset.id;
            const chocolateName = this.querySelector('.chocolate-card-name').textContent;
            
            console.log(`Chocolate clicked: ${chocolateName} (ID: ${chocolateId})`);
            
            // 상세 페이지 이동 (추후 구현)
            // window.location.href = `/chocolate/detail/${chocolateId}`;
            
            // 임시: 클릭 효과
            showAlert(`${chocolateName} 선택!`, 'info');
        });
        
        // 마우스 커서 스타일
        card.style.cursor = 'pointer';
    });
}

/**
 * 초콜릿 검색 기능 (추후 구현용)
 * @param {string} keyword - 검색 키워드
 */
function searchChocolate(keyword) {
    console.log(`Searching for: ${keyword}`);
    // API 호출하여 검색 결과 표시
}

/**
 * 가격순 정렬 기능 (추후 구현용)
 * @param {string} order - 정렬 순서 (asc, desc)
 */
function sortByPrice(order) {
    console.log(`Sorting by price: ${order}`);
    // API 호출하여 정렬된 결과 표시
}

