-- 기사님 3명, 관리자 1명 생성
INSERT INTO TB_USER (user_id, user_name, password, role) VALUES 
('admin', '관리자', '1234', 'ADMIN'),
('kim', '김철수', '1234', 'ENGINEER'),
('lee', '이영희', '1234', 'ENGINEER'),
('park', '박민수', '1234', 'ENGINEER');

-- 부품 생성
-- 1. 구동기 (Actuator)
INSERT INTO TB_PRODUCT (category, product_name, stock_cnt) VALUES 
('구동기', '구동기 (LW 타입)', 150),
('구동기', '구동기 (S 타입)', 80),
('구동기', '구동기 (LR 타입)', 12),
('구동기', '구동기 (V 타입)', 200),
('구동기', '구동기 (데이터)', 45),
('구동기', '구동기 (VUI)', 30);

-- 2. 밸브 (Valve)
INSERT INTO TB_PRODUCT (category, product_name, stock_cnt) VALUES 
('밸브', '정유량 밸브', 100),
('밸브', 'MM 밸브 (15A)', 5);

-- 3. 제어기 (Controller)
INSERT INTO TB_PRODUCT (category, product_name, stock_cnt) VALUES 
('제어기', '제어기 (데이터/지역/코콤 호환)', 50),
('제어기', '제어기 (경동/현대 호환)', 60),
('제어기', '제어기 (귀뚜라미 호환)', 20),
('제어기', '제어기 (린나이 호환)', 8);

-- 4. 조절기 (Thermostat)
INSERT INTO TB_PRODUCT (category, product_name, stock_cnt) VALUES 
('조절기', '각방조절기 (SSC-450D)', 100),
('조절기', '각방조절기 (SSC-600)', 120),
('조절기', '메인조절기 (SMC-600)', 40),
('조절기', '메인조절기 (SMC-900)', 15),
('조절기', '각방조절기 (SSC-755)', 200),
('조절기', '월패드 매립형 조절기', 10);

-- 5. 기타 자재 (밸브콘, 육각)
INSERT INTO TB_PRODUCT (category, product_name, stock_cnt) VALUES 
('밸브콘', '밸브콘 (표준)', 300),
('육각', '육각 (소형)', 500),
('육각', '육각 (대형)', 250);