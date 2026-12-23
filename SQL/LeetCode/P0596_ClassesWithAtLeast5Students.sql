CREATE DATABASE IF NOT EXISTS leetcode_sql;
USE leetcode_sql;

CREATE TABLE Courses (
    student VARCHAR(255),
    class VARCHAR(255)
);

INSERT INTO Courses (student, class) VALUES
('A', 'Math'),
('B', 'English'),
('C', 'Math'),
('D', 'Biology'),
('E', 'Math'),
('F', 'Computer'),
('G', 'Math'),
('H', 'Math'),
('I', 'Math');

SELECT * FROM Courses;

-- =====================================
-- YOUR SOLUTION STARTS HERE
-- =====================================


-- =====================================
-- YOUR SOLUTION ENDS HERE
-- =====================================