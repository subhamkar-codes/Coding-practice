USE leetcode_sql;

-- Create Employee table
-- CREATE TABLE Employee (
--     empId INT PRIMARY KEY,
--     name VARCHAR(255),
--     supervisor INT,
--     salary INT
-- );

-- Create Bonus table
-- CREATE TABLE Bonus (
--     empId INT PRIMARY KEY,
--     bonus INT
-- );

-- Insert employee records
-- INSERT INTO Employee VALUES
-- (3, 'Brad', NULL, 4000),
-- (1, 'John', 3, 1000),
-- (2, 'Dan', 3, 2000),
-- (4, 'Thomas', 3, 4000);

-- Insert bonus records
-- INSERT INTO Bonus VALUES
-- (2, 500),
-- (4, 2000);

-- Verify tables
SELECT * FROM Employee;
SELECT * FROM Bonus;

-- =================================
-- YOUR SOLUTION STARTS HERE
-- =================================
SELECT name , bonus.bonus
FROM Employee
LEFT JOIN Bonus
ON employee.empId = bonus.empId
WHERE Bonus.bonus < 1000 OR isnull(bonus.bonus) ;

-- =================================
-- YOUR SOLUTION ENDS HERE
-- =================================

DROP TABLE Bonus;
DROP TABLE Employee;

SHOW TABLES;