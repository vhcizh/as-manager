-- 1. 사용자 (엔지니어/관리자) 테이블
CREATE TABLE TB_USER (
    user_id     VARCHAR(50)  NOT NULL COMMENT '사용자 ID',
    user_name   VARCHAR(50)  NOT NULL    COMMENT '이름',
    password    VARCHAR(100) NOT NULL    COMMENT '비밀번호',
    role        VARCHAR(20)  NOT NULL    COMMENT '권한 (ADMIN, ENGINEER)',
    join_date   DATETIME     DEFAULT NOW() COMMENT '입사일',
    PRIMARY KEY (user_id)
) COMMENT = '사용자 정보';

-- 2. 자재 (부품) 테이블
CREATE TABLE TB_PRODUCT (
    product_id   INT NOT NULL AUTO_INCREMENT 	COMMENT '부품 ID',
    product_name VARCHAR(100) NOT NULL          COMMENT '부품명',
    category     VARCHAR(50)                    COMMENT '카테고리',
    stock_cnt    INT DEFAULT 0                  COMMENT '현재 재고량',
    PRIMARY KEY (product_id)
) COMMENT = '자재 정보';

-- 3. AS 접수 대장 테이블
CREATE TABLE TB_AS_RECEIPT (
    receipt_id      BIGINT NOT NULL AUTO_INCREMENT	COMMENT '접수 번호',
    customer_name   VARCHAR(50)  NOT NULL 			COMMENT '고객명',
    customer_phone  VARCHAR(20)                     COMMENT '연락처',
    symptom         TEXT                            COMMENT '고장 증상',
    status          VARCHAR(20)  DEFAULT '접수'		COMMENT '상태 (접수, 처리중, 완료)',
    engineer_id     VARCHAR(50)                		COMMENT '담당 기사 ID',
    action_report   TEXT                            COMMENT '조치 내용 및 사유',
    created_at      DATETIME     DEFAULT NOW()   	COMMENT '접수일',
    completed_at    DATETIME                  		COMMENT '처리 완료일',
    PRIMARY KEY (receipt_id),
    FOREIGN KEY (engineer_id) REFERENCES TB_USER(user_id)
) COMMENT = 'AS 접수 대장';

-- 4. 자재 사용 내역 (어떤 AS에 어떤 부품을 썼나)
CREATE TABLE TB_AS_PART_USE (
    use_id      BIGINT NOT NULL AUTO_INCREMENT	COMMENT 'PK',
    receipt_id  BIGINT NOT NULL  				COMMENT 'AS 접수 번호',
    product_id  INT    NOT NULL 				COMMENT '사용 부품 ID',
    quantity    INT    DEFAULT 1 				COMMENT '사용 수량',
    PRIMARY KEY (use_id),
    FOREIGN KEY (receipt_id) REFERENCES TB_AS_RECEIPT(receipt_id),
    FOREIGN KEY (product_id) REFERENCES TB_PRODUCT(product_id)
) COMMENT = '자재 사용 이력';