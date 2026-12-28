USE leetcode_sql;
-- ============================================
-- LeetCode 627: Swap Sex of Employees
-- Difficulty: Easy
-- Language: MySQL
-- ============================================

-- 1. TABLE CREATION
-- CREATE TABLE Salary (
--     id INT PRIMARY KEY,
--     name VARCHAR(100),
--     sex ENUM('m', 'f'),
--     salary INT
-- );

-- 2. INSERT SAMPLE DATA
-- INSERT INTO Salary (id, name, sex, salary) VALUES
-- (1, 'A', 'm', 2500),
-- (2, 'B', 'f', 1500),
-- (3, 'C', 'm', 5500),
-- (4, 'D', 'f', 500);

-- 3. VERIFY SAMPLE DATA
SELECT * FROM Salary;

-- 4. SOLUTION
UPDATE salary
SET  sex =
	CASE
	WHEN sex = 'f'
    THEN 'm'
    ELSE 'f'
	END;



-- 5. CLEANUP
DROP TABLE IF EXISTS Salary;
