
-- ==========================================
-- LeetCode 1084: Sales Analysis III
-- ==========================================

CREATE DATABASE IF NOT EXISTS leetcode_sql;
USE leetcode_sql;

-- 1. TABLE CREATION


-- CREATE TABLE Product (
--     product_id INT PRIMARY KEY,
--     product_name VARCHAR(50)
-- );

-- CREATE TABLE Sales (
--     sale_id INT PRIMARY KEY,
--     product_id INT,
--     sale_date DATE,
--     sale_price INT,
--     FOREIGN KEY (product_id) REFERENCES Product(product_id)
-- );

-- 2. SAMPLE DATA INSERTION

-- INSERT INTO Product (product_id, product_name)
-- VALUES
-- (1, 'S8'),
-- (2, 'G4'),
-- (3, 'iPhone');

-- INSERT INTO Sales (sale_id, product_id, sale_date, sale_price)
-- VALUES
-- (1, 1, '2019-01-21', 2000),
-- (2, 1, '2019-02-17', 800),
-- (3, 2, '2019-06-02', 800),
-- (4, 3, '2019-05-13', 2800);

-- 3. DATA VERIFICATION

SELECT * FROM Product;
SELECT * FROM Sales;

-- 4. SOLUTION QUERY

-- Write your query here.
SELECT Product.product_id , Product.product_name
FROM Product
INNER JOIN Sales
ON Product.product_id =Sales.product_id
GROUP BY product_id
HAVING MIN(CASE
    WHEN sale_date >= '2019-01-01' 
		AND sale_date <= '2019-03-31' THEN 1
    ELSE 0
END) = 1;

SELECT product_id, product_name
FROM Product
WHERE product_id IN (
    SELECT product_id
    FROM Sales
    GROUP BY product_id
    HAVING 
        MIN(sale_date) >= '2019-01-01'
        AND MAX(sale_date) <= '2019-03-31'
);


-- 5. CLEANUP

DROP TABLE IF EXISTS Sales;
DROP TABLE IF EXISTS Product;
