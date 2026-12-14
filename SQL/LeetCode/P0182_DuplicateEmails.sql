USE leetcode_sql;

-- TABLE CREATION 
-- CREATE TABLE Person (
--     id INT PRIMARY KEY,
--     email VARCHAR(255)
-- );

-- DATA INSERTION
-- INSERT INTO Person (id, email) VALUES
-- (1, 'a@b.com'),
-- (2, 'c@d.com'),
-- (3, 'a@b.com');

SELECT * FROM Person;

-- SOLUTION
-- select email
-- from  person
-- group by email 
-- having count(email) > 1;

-- DROP the Table

DROP TABLE Person; 
