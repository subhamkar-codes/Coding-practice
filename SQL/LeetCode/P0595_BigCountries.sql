-- CREATE DATABASE IF NOT EXISTS leetcode_sql;
USE leetcode_sql;

-- CREATE TABLE World (
--     name VARCHAR(255) PRIMARY KEY,
--     continent VARCHAR(255),
--     area INT,
--     population BIGINT,
--     gdp BIGINT
-- );

-- INSERT INTO World (name, continent, area, population, gdp) VALUES
-- ('Afghanistan', 'Asia', 652230, 25500100, 20343000000),
-- ('Albania', 'Europe', 28748, 2831741, 12960000000),
-- ('Algeria', 'Africa', 2381741, 37100000, 188681000000),
-- ('Andorra', 'Europe', 468, 78115, 3712000000),
-- ('Angola', 'Africa', 1246700, 20609294, 100990000000);

SELECT * FROM World;

-- =====================================
-- YOUR SOLUTION STARTS HERE
-- =====================================
	SELECT name , population , area 
    FROM world 
    WHERE population >= 25000000 OR area >= 3000000;

-- =====================================
-- YOUR SOLUTION ENDS HERE
-- =====================================

DROP TABLE World;

SHOW TABLES;