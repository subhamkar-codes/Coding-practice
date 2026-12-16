-- ============================================
-- LEETCODE 196: DELETE DUPLICATE EMAILS
-- DATABASE: leetcode_sql
-- ============================================


-- STEP 1: Select database
USE leetcode_sql;


-- STEP 2: Create Person table
-- CREATE TABLE Person (
--     id INT PRIMARY KEY,          -- Unique person ID
--     email VARCHAR(255)           -- Person's email address
-- );


-- STEP 3: Insert sample records
-- INSERT INTO Person (id, email) VALUES
-- (1, 'john@example.com'),
-- (2, 'bob@example.com'),
-- (3, 'john@example.com');


-- STEP 4: Display original records
SELECT * FROM Person;


-- ============================================
-- STEP 5: YOUR SOLUTION
-- Write your DELETE query below.
-- ============================================


-- YOUR QUERY STARTS HERE:
	
    DELETE p
    FROM person p
	JOIN person q
    ON p.email = q.email
    WHERE (p.id > q.id);	

-- YOUR QUERY ENDS HERE:


-- STEP 6: Verify remaining records
SELECT * FROM Person;




DROP TABLE Person;