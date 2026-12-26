-- ============================================
-- LeetCode 619: Biggest Single Number
-- Difficulty: Easy
-- Language: MySQL
-- ============================================

-- CREATE DATABASE IF NOT EXISTS leetcode_sql;
-- USE leetcode_sql;


-- 1. CREATE TABLE

-- CREATE TABLE MyNumbers (
--     num INT
-- );

-- 2. INSERT SAMPLE DATA

-- INSERT INTO MyNumbers (num) VALUES
-- (8), (8), (3), (3), (1), (4), (5), (6);

-- 3. VERIFY DATA

SELECT * FROM MyNumbers;


-- 4. SOLUTION
SELECT MAX(num) AS num
FROM (
    SELECT num
    FROM MyNumbers
    GROUP BY num
    HAVING COUNT(num) = 1
) AS temp;

	
			


-- 5. CLEANUP

DROP TABLE IF EXISTS MyNumbers;