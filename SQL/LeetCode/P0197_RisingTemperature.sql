USE leetcode_sql;

-- Create Weather table
-- CREATE TABLE Weather (
--     id INT PRIMARY KEY,
--     recordDate DATE,
--     temperature INT
-- );

-- Insert sample records
-- INSERT INTO Weather (id, recordDate, temperature) VALUES
-- (1, '2015-01-01', 10),
-- (2, '2015-01-02', 25),
-- (3, '2015-01-03', 20),
-- (4, '2015-01-04', 30);

-- View the data
SELECT * FROM Weather;

-- =================================
-- YOUR SOLUTION STARTS HERE
-- =================================
SELECT today.id
FROM Weather today
JOIN Weather yesterday
    ON yesterday.recordDate = DATE_SUB(today.recordDate, INTERVAL 1 DAY)
WHERE today.temperature > yesterday.temperature;

-- =================================
-- YOUR SOLUTION ENDS HERE
-- =================================

DROP TABLE Weather;