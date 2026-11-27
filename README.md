# Spring Boot Study & Simple Board

스프링 부트(Spring Boot)의 핵심 개념을 학습하고, 이를 바탕으로 직접 간단한 게시판을 구현해 본 저장소입니다.

---

## 📁 프로젝트 구조

```text
├── hello-spring/     # 스프링 핵심 원리 및 웹 기초 학습 코드
└── simpleboard/      # 학습 내용을 바탕으로 구현한 간단한 게시판 프로젝트
```

---

## 📌 디렉터리 소개

### 1. `hello-spring`
스프링 부트의 동작 원리와 웹 개발의 전반적인 흐름을 익히기 위해 작성한 학습용 프로젝트입니다.
* **주요 학습 내용**
  * 스프링 웹 개발 기초 (정적 컨텐츠, MVC와 템플릿 엔진, API)
  * 회원 관리 예제 (도메인, 리포지토리, 서비스, 컨트롤러 계층 구조)
  * 스프링 빈(Bean)과 의존관계 설정 (컴포넌트 스캔, 자바 코드로 직접 등록)
  * 데이터 접근 기술 (H2 데이터베이스, 순수 JDBC, JdbcTemplate, JPA, 스프링 데이터 JPA)
  * AOP(Aspect Oriented Programming) 개념 및 적용

### 2. `simpleboard`
`hello-spring`에서 학습한 내용을 토대로 직접 설계하고 구현한 간단한 게시판 웹 애플리케이션입니다.
* **주요 기능**
  * 게시글 작성 (제목, 작성자, 본문, 삭제용 비밀번호 등록)
  * 전체 게시글 목록 조회
  * 게시글 상세 본문 조회
  * 비밀번호 확인을 통한 게시글 삭제
* **적용 기술**
  * Spring Boot, Spring Web MVC
  * Thymeleaf 
  * Spring Data JPA / H2 Database 
