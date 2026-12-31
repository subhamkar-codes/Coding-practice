
-- ============================================
-- LeetCode 1075: Project Employees I
-- Difficulty: Easy
-- Language: MySQL
-- ============================================

-- 1. DATABASE AND TABLE CREATION

CREATE DATABASE IF NOT EXISTS LeetCodeSQL;
USE LeetCodeSQL;

-- CREATE TABLE Employee (
--     employee_id INT PRIMARY KEY,
--     name VARCHAR(100),
--     experience_years INT
-- );

-- CREATE TABLE Project (
--     project_id INT,
--     employee_id INT,
--     PRIMARY KEY (project_id, employee_id),
--     FOREIGN KEY (employee_id) REFERENCES Employee(employee_id)
-- );

-- 2. INSERT SAMPLE DATA

-- INSERT INTO Employee (employee_id, name, experience_years) VALUES
-- (1, 'Khaled', 3),
-- (2, 'Ali', 2),
-- (3, 'John', 1),
-- (4, 'Doe', 2);

-- INSERT INTO Project (project_id, employee_id) VALUES
-- (1, 1),
-- (1, 2),
-- (1, 3),
-- (2, 1),
-- (2, 4);

-- 3. VERIFY SAMPLE DATA

SELECT * FROM Employee;
SELECT * FROM Project;

-- 4. SOLUTION
SELECT project_id,ROUND(SUM(Employee.experience_years) / COUNT(Project.employee_id),2) AS average_years
FROM Project
INNER JOIN Employee
ON Project.employee_id = Employee.employee_id
GROUP BY project_id;




-- 5. CLEANUP

DROP TABLE IF EXISTS Project;
DROP TABLE IF EXISTS Employee;
