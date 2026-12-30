CREATE DATABASE IF NOT EXISTS leetcode_sql;
USE leetcode_sql;
-- ============================================
-- LeetCode 1068: Product Sales Analysis I
-- Difficulty: Easy
-- Language: MySQL
-- ============================================

-- 1. TABLE CREATION

-- CREATE TABLE Product (
--     product_id INT PRIMARY KEY,
--     product_name VARCHAR(100)
-- );

-- CREATE TABLE Sales (
--     sale_id INT,
--     product_id INT,
--     year INT,
--     quantity INT,
--     price INT,
--     PRIMARY KEY (sale_id, year),
--     FOREIGN KEY (product_id) REFERENCES Product(product_id)
-- );

-- 2. INSERT SAMPLE DATA

-- INSERT INTO Product (product_id, product_name) VALUES
-- (100, 'Nokia'),
-- (200, 'Apple'),
-- (300, 'Samsung');

-- INSERT INTO Sales (sale_id, product_id, year, quantity, price) VALUES
-- (1, 100, 2008, 10, 5000),
-- (2, 100, 2009, 12, 5000),
-- (7, 200, 2011, 15, 9000);

-- 3. VERIFY SAMPLE DATA

SELECT * FROM Product;
SELECT * FROM Sales;

-- 4. SOLUTION
SELECT product_name, year, price
FROM Sales
INNER JOIN Product
ON Sales.product_id = Product.product_id;

-- 5. CLEANUP

-- DROP TABLE IF EXISTS Sales;
-- DROP TABLE IF EXISTS Product;
