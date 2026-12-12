-- =====================================
-- LeetCode 175: Combine Two Tables
-- =====================================

-- DATABASE SETUP
-- CREATE DATABASE leetcode_sql;

USE leetcode_sql;


-- TABLE CREATION
-- CREATE TABLE Person (...);
-- CREATE TABLE Address (...);


-- SAMPLE DATA
-- INSERT INTO Person (...);
-- INSERT INTO Address (...);


-- SOLUTION
-- Your query goes here.



select firstName , lastName , city , state 
from person 
left join address 
on address.personId = person.personId;

select * from address;
select * from person;
