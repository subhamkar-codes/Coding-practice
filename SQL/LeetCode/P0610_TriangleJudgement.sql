-- ============================================
-- LeetCode 610: Triangle Judgement
-- Difficulty: Easy
-- Language: MySQL
-- ============================================


-- 1. TABLE CREATION

CREATE TABLE Triangle (
    x INT,
    y INT,
    z INT
);


-- -- 2. INSERT SAMPLE DATA

INSERT INTO Triangle (x, y, z) VALUES
(13, 15, 30),
(10, 20, 15);


-- -- 3. VERIFY SAMPLE DATA

SELECT * FROM Triangle;


-- -- 4. SOLUTION

SELECT 
    x, y, z,
    CASE 
        WHEN (x + y + z - GREATEST(x, y, z)) > GREATEST(x, y, z)
            THEN 'Yes'
        ELSE 'No'
    END AS triangle
FROM Triangle;


-- 5. DROP TABLE

DROP TABLE IF EXISTS Triangle;