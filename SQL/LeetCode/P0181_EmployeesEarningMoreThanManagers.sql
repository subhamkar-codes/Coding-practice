-- ==========================================
-- LeetCode 181: Employees Earning More Than Their Managers
-- Difficulty: Easy
-- ==========================================

-- DATABASE SETUP

USE leetcode_sql;


-- TABLE CREATION

-- CREATE TABLE Employee (
--     id INT PRIMARY KEY,
--     name VARCHAR(50),
--     salary INT,
--     managerId INT
-- );


-- SAMPLE DATA

-- INSERT INTO Employee (id, name, salary, managerId)
-- VALUES
-- (1, 'Joe', 70000, 3),
-- (2, 'Henry', 80000, 4),
-- (3, 'Sam', 60000, NULL),
-- (4, 'Max', 90000, NULL);


-- VERIFY DATA

SELECT * FROM Employee;


-- ==========================================
-- SOLUTION
-- ==========================================
select e.name as employee
FROM Employee e
JOIN Employee m
ON e.managerId = m.id
where e.salary > m.salary;


-- DROP THE TABLE
 DROP TABLE Employee;