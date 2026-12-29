-- CREATE DATABASE IF NOT EXISTS leetcode_sql;
USE leetcode_sql;

-- ============================================
-- LeetCode 1050: Actors and Directors Who
-- Cooperated At Least Three Times
-- Difficulty: Easy
-- Language: MySQL
-- ============================================

-- 1. TABLE CREATION
-- CREATE TABLE ActorDirector (
--     actor_id INT,
--     director_id INT,
--     timestamp INT PRIMARY KEY
-- );

-- 2. INSERT SAMPLE DATA
-- INSERT INTO ActorDirector (actor_id, director_id, timestamp) VALUES
-- (1, 1, 0),
-- (1, 1, 1),
-- (1, 1, 2),
-- (1, 2, 3),
-- (1, 2, 4),
-- (2, 1, 5),
-- (2, 1, 6);

-- 3. VERIFY SAMPLE DATA
SELECT * FROM ActorDirector;

-- 4. SOLUTION
SELECT actor_id, director_id
FROM ActorDirector
GROUP BY director_id , actor_id
HAVING COUNT(actor_id) >= 3;
   

-- 5. CLEANUP
DROP TABLE IF EXISTS ActorDirector;
