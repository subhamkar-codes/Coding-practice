USE leetcode_sql;

-- Create Activity table
-- CREATE TABLE Activity (
--     player_id INT,
--     device_id INT,
--     event_date DATE,
--     games_played INT,
--     PRIMARY KEY (player_id, event_date)
-- );

-- Insert sample records
-- INSERT INTO Activity VALUES
-- (1, 2, '2016-03-01', 5),
-- (1, 2, '2016-05-02', 6),
-- (2, 3, '2017-06-25', 1),
-- (3, 1, '2016-03-02', 0),
-- (3, 4, '2018-07-03', 5);

-- View table
SELECT * FROM Activity;

-- =================================
-- YOUR SOLUTION STARTS HERE
-- =================================


SELECT player_id,min(event_date) AS first_login
FROM activity
GROUP BY player_id;

-- =================================
-- YOUR SOLUTION ENDS HERE
-- =================================

-- Remove the Activity table
DROP TABLE Activity;

-- Verify that it was removed
SHOW TABLES;