USE leetcode_sql;

-- Create Customer table
-- CREATE TABLE Customer (
--     id INT PRIMARY KEY,
--     name VARCHAR(25),
--     referee_id INT
-- );

-- Insert sample records
-- INSERT INTO Customer VALUES
-- (1, 'Will', NULL),
-- (2, 'Jane', NULL),
-- (3, 'Alex', 2),
-- (4, 'Bill', NULL),
-- (5, 'Zack', 1),
-- (6, 'Mark', 2);

-- Verify table
SELECT * FROM Customer;

-- =================================
-- YOUR SOLUTION STARTS HERE
-- =================================
	SELECT name
    FROM customer
    WHERE referee_id != 2 
    OR referee_id IS NULL;

-- =================================
-- YOUR SOLUTION ENDS HERE
-- =================================

DROP TABLE Customer;

SHOW TABLES;