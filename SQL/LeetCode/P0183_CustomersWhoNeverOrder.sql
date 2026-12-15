-- ============================================
-- LEETCODE 183: CUSTOMERS WHO NEVER ORDER
-- DATABASE: leetcode_sql
-- ============================================


-- STEP 1: Select database
-- USE leetcode_sql;


-- STEP 2: Create Customers table
-- CREATE TABLE Customers (
--     id INT PRIMARY KEY,          -- Unique customer ID
--     name VARCHAR(50)             -- Customer name
-- );


-- STEP 3: Create Orders table
-- CREATE TABLE Orders (
--     id INT PRIMARY KEY,          -- Unique order ID
--     customerId INT               -- ID of customer who placed the order
-- );


-- STEP 4: Insert customer records
-- INSERT INTO Customers (id, name) VALUES
-- (1, 'Joe'),
-- (2, 'Henry'),
-- (3, 'Sam'),
-- (4, 'Max');


-- STEP 5: Insert order records
-- INSERT INTO Orders (id, customerId) VALUES
-- (1, 3),
-- (2, 1);


-- STEP 6: Display Customers table
-- SELECT * FROM Customers;


-- STEP 7: Display Orders table
-- SELECT * FROM Orders;


-- ============================================
-- STEP 8: YOUR SOLUTION
-- Write your SQL query below.
-- ============================================


-- YOUR QUERY STARTS HERE:

-- SELECT customers.name AS Customers
-- FROM customers
-- LEFT JOIN orders
-- ON customers.id = orders.customerId
-- WHERE customerId IS null;

-- YOUR QUERY ENDS HERE:



-- Drop Orders table first
DROP TABLE Orders;

-- Drop Customers table
DROP TABLE Customers;