DROP PROCEDURE IF EXISTS SP_GENERATE_DUMMY_DATA;

DELIMITER $$
CREATE PROCEDURE SP_GENERATE_DUMMY_DATA()
BEGIN
    DECLARE i INT DEFAULT 1;
    DECLARE rand_user VARCHAR(50);
    DECLARE rand_status VARCHAR(20);
    DECLARE rand_date DATETIME;
    DECLARE new_receipt_id BIGINT;
    DECLARE total_product_count INT;
    DECLARE rand_product_id INT;
    DECLARE days_diff INT;
    DECLARE rnd_val DOUBLE;
    
    SELECT COUNT(*) INTO total_product_count FROM TB_PRODUCT;

    START TRANSACTION;

    WHILE i <= 1000 DO -- 1,000건 (필요에 따라 조정)
        
        -- 1. 랜덤 기사 배정
        SET rand_user = ELT(FLOOR(1 + (RAND() * 3)), 'kim', 'lee', 'park');
        
        -- 2. 날짜 생성 (2025년 1월 1일부터 오늘까지)
        SET rand_date = DATE_ADD('2025-01-01', INTERVAL FLOOR(RAND() * 360) DAY);
        
        -- 3. [핵심 로직] 날짜에 따른 상태 결정
        SET days_diff = DATEDIFF(NOW(), rand_date);
        SET rnd_val = RAND();
        
        IF days_diff < 7 THEN
            -- 1) 최근 7일 이내 데이터 -> 아직 처리 안 됨 (접수 80%, 취소 10%, 보류 10%)
            IF rnd_val < 0.8 THEN SET rand_status = '접수';
            ELSEIF rnd_val < 0.95 THEN SET rand_status = '취소';
            ELSE SET rand_status = '보류';
            END IF;
        ELSE
            -- 2) 옛날 데이터다 -> 처리 끝남 (완료 80%, 취소 10%, 보류 10%)
            IF rnd_val < 0.8 THEN SET rand_status = '완료';
            ELSEIF rnd_val < 0.95 THEN SET rand_status = '취소';
            ELSE SET rand_status = '보류';
            END IF;
        END IF;

        -- 4. 접수 데이터 INSERT
        INSERT INTO TB_AS_RECEIPT (customer_name, customer_phone, symptom, status, engineer_id, created_at)
        VALUES (
            CONCAT('고객', i),
            CONCAT('010-', FLOOR(1000 + RAND() * 8999), '-', FLOOR(1000 + RAND() * 8999)),
            ELT(FLOOR(1 + (RAND() * 5)), '난방 안됨 (E1)', '배관 누수', '조절기 전원 불량', '온도 조절 안됨', '단순 문의'), 
            rand_status,
            rand_user,
            rand_date
        );
        
        SET new_receipt_id = LAST_INSERT_ID();

        -- 5. '완료' 상태일 때만 자재 사용 내역 추가 + 완료일자 업데이트
        IF rand_status = '완료' THEN
            SET rand_product_id = FLOOR(1 + (RAND() * total_product_count));

            INSERT INTO TB_AS_PART_USE (receipt_id, product_id, quantity)
            VALUES (
                new_receipt_id, 
                rand_product_id, 
                FLOOR(1 + (RAND() * 3)) -- 1~3개 랜덤 사용
            );
            
            -- 완료일은 접수일 + 1~5일 뒤
            UPDATE TB_AS_RECEIPT 
            SET completed_at = DATE_ADD(rand_date, INTERVAL FLOOR(1 + RAND() * 5) DAY)
            WHERE receipt_id = new_receipt_id;
        END IF;

        IF MOD(i, 1000) = 0 THEN
            COMMIT;
            START TRANSACTION;
        END IF;

        SET i = i + 1;
    END WHILE;

    COMMIT;
END$$
DELIMITER ;