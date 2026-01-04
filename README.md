# 🛠️ AS & 자재 통합 관리 시스템 (Toy Project)

![Java](https://img.shields.io/badge/Java-17-007396?style=flat&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-6DB33F?style=flat&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=flat&logo=mysql&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Green?style=flat&logo=thymeleaf&logoColor=white)

## 📖 프로젝트 소개
> **"실무의 불편함에서 시작된, 업무 자동화 토이 프로젝트"**

현업(영업지원)에서 근무하며 겪었던 **카카오톡/수기/엑셀 기반 업무의 비효율성과 데이터 누락 문제**를 해결해보고자 기획한 개인 프로젝트입니다.
기존의 파편화된 업무를 웹 기반 시스템으로 통합하여, **데이터 정합성 확보**와 **업무 흐름 개선**에 중점을 두었습니다.

<br>

## ⚙️ 시스템 설계


<details>
<summary> [ERD 설계]</summary>
데이터 무결성을 최우선으로 고려하여 접수와 자재사용 관계를 1:N으로 정규화하고, 사용자 권한 및 제품 재고 관리를 위한 테이블을 설계했습니다.

![ERD](./images/as_erd.jpg)
</details>


<br>

## 📸 주요 기능

| 구분     | 기존 업무 방식 (AS-IS)                        | 개선된 시스템 (TO-BE)                    | 기대 효과 (Impact)                       |
|:-------|:----------------------------------------|:-----------------------------------|:-------------------------------------|
| AS 접수  | 📝 협업툴(플로우) 일지를 보고 수동으로 전산 재입력 (이중 작업)  | 🖱️ 통합 시스템에서 접수부터 처리까지 원스톱 관리      | 데이터 입력 시간 50% 단축 및 휴먼 에러(오타) 방지      |
| 자재 관리  | 📦 중복 발주(비용 낭비) or 자재 부족(업무 지연)         | 🔄 실시간 재고 연동 및 3개월 평균 사용량 기반 발주 추천 | 불필요한 예산 소모 방지 및 적정 재고 유지             |
| 타겟 마케팅 | 📥 엑셀 페이지별 다운로드 후 수동 취합, '밸브' 등 키워드 필터링 | ⚡ 자재명 검색 기능 지원 & 전체 데이터 원클릭 다운로드   | 누수 고객 문자 발송을 위한 **데이터 추출 시간 90% 단축** |

<details>
<summary>대표 화면</summary>
<br>

 ![AS관리](./images/as_list.png)

<br>

 ![자재추천](./images/order_list.png)

</details>

<br>

## 💻 트러블슈팅
### 1. N+1 문제 해결 (조회 성능 최적화)
* **상황:** 리스트 조회 시, 각 건마다 사용된 자재 정보를 가져오기 위해 과도한 쿼리가 발생하는 문제.
* **해결:** 리스트 화면의 목적(조회)에 맞춰 서브쿼리와 `GROUP_CONCAT`을 활용, 단 1회의 쿼리로 데이터를 조회하도록 성능 튜닝.

### 2. 데이터 무결성을 위한 프로시저 활용
* **상황:** 애플리케이션 레벨에서 재고를 차감할 경우, 다수 요청 시 데이터 불일치 가능성 존재.
* **해결:** 핵심 비즈니스 로직(이력 저장+재고 차감)을 **DB Stored Procedure**로 캡슐화하고 트랜잭션을 적용하여 안정성 확보.

<br>


## 🚀 설치 및 실행 방법

**1. 프로젝트 클론**

```bash

git clone https://github.com/본인아이디/as-manager.git
cd as-manager

```

<br>

**2. application.properties 설정**
```
src/main/resources/application-example.properties
```
위 파일을 복사하여 application.properties로 이름 변경
본인의 DB 환경에 맞게 ```url```, ```username```, ```password``` 수정

<br>

**3. 데이터베이스 초기 설정 (MySQL)**
1. SQL 스크립트 실행
   - ```src/main/resources/sql/AS_테이블생성.sql```
   - ```src/main/resources/sql/AS_초기데이터.sql```
   - ```src/main/resources/sql/AS_더미데이터.sql```
   
2. 프로시저 호출
   - ```CALL SP_GENERATE_DUMMY_DATA();```

<br>

**4. 애플리케이션 실행**
- ```AsManagerApplication.java``` 실행 (Run) 
또는 
    ```bash 
    ./gradlew bootRun
    ```

<br>

**5. 접속**

브라우저에서 http://localhost:8080/as/list 접속