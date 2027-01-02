
-- ==========================================
-- LeetCode 1141: User Activity for the Past 30 Days I
-- ==========================================

CREATE DATABASE IF NOT EXISTS leetcode_sql;
USE leetcode_sql;

-- 1. TABLE CREATION

-- DROP TABLE IF EXISTS Activity;

-- CREATE TABLE Activity (
--     user_id INT,
--     session_id INT,
--     activity_date DATE,
--     activity_type VARCHAR(50)
-- );

-- 2. SAMPLE DATA INSERTION

-- INSERT INTO Activity (user_id, session_id, activity_date, activity_type)
-- VALUES
-- (1, 1, '2019-07-20', 'open_session'),
-- (1, 1, '2019-07-20', 'scroll_down'),
-- (1, 1, '2019-07-20', 'end_session'),
-- (2, 4, '2019-07-20', 'send_message'),
-- (2, 4, '2019-07-21', 'send_message'),
-- (3, 2, '2019-07-21', 'open_session'),
-- (3, 2, '2019-07-21', 'send_message'),
-- (3, 2, '2019-07-21', 'end_session'),
-- (4, 3, '2019-06-25', 'open_session'),
-- (4, 3, '2019-06-25', 'end_session');

-- 3. DATA VERIFICATION

SELECT * FROM Activity;

-- 4. SOLUTION QUERY



-- 5. CLEANUP

-- DROP TABLE IF EXISTS Activity;
