-- ============================================
-- LeetCode 620: Not Boring Movies
-- Difficulty: Easy
-- Language: MySQL
-- ============================================

-- 1. TABLE CREATION
-- CREATE TABLE Cinema (
--     id INT,
--     movie VARCHAR(255),
--     description VARCHAR(255),
--     rating FLOAT
-- );

-- 2. INSERT SAMPLE DATA
-- INSERT INTO Cinema (id, movie, description, rating) VALUES
-- (1, 'War', 'great 3D', 8.9),
-- (2, 'Science', 'fiction', 8.5),
-- (3, 'irish', 'boring', 6.2),
-- (4, 'Ice song', 'Fantacy', 8.6),
-- (5, 'House card', 'Interesting', 9.1);

-- 3. VERIFY SAMPLE DATA
SELECT * FROM Cinema;

-- 4. SOLUTION
SELECT id, movie,description, rating
FROM Cinema
WHERE id % 2 = 1
AND description != 'boring'
ORDER BY rating DESC;


-- 5. CLEANUP
-- DROP TABLE IF EXISTS Cinema;