USE leetcode_sql;

-- Create Orders table
-- CREATE TABLE Orders (
--     order_number INT PRIMARY KEY,
--     customer_number INT
-- );

-- Insert sample records
-- INSERT INTO Orders VALUES
-- (1, 1),
-- (2, 2),
-- (3, 3),
-- (4, 3);

-- Verify table
SELECT * FROM Orders;

-- =================================
-- YOUR SOLUTION STARTS HERE
-- =================================
	WITH order_counts AS (
    SELECT customer_number, COUNT(order_number) AS total_orders
    FROM orders
    GROUP BY customer_number
)
SELECT customer_number
FROM order_counts
WHERE total_orders = (SELECT MAX(total_orders) FROM order_counts);
    

-- =================================
-- YOUR SOLUTION ENDS HERE
-- =================================


DROP TABLE Orders;

SHOW TABLES;