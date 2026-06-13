-- ============================================================
-- E-Learning Platform — Database Reset Script
-- Run this BEFORE running the HTTP test suite (Sections 1-9)
-- This clears ALL data so the tests can start fresh.
-- ============================================================

CREATE DATABASE IF NOT EXISTS elearning_db;
USE elearning_db;

SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE certificates;
TRUNCATE TABLE enrollments;
TRUNCATE TABLE quizzes;
TRUNCATE TABLE video_courses;
TRUNCATE TABLE text_courses;
TRUNCATE TABLE courses;
TRUNCATE TABLE students;
TRUNCATE TABLE instructors;
TRUNCATE TABLE admins;
TRUNCATE TABLE users;
SET FOREIGN_KEY_CHECKS = 1;

-- Verify all tables are empty
SELECT 'USERS' AS tbl, COUNT(*) AS n FROM users         UNION ALL
SELECT 'COURSES',      COUNT(*) FROM courses             UNION ALL
SELECT 'ENROLLMENTS',  COUNT(*) FROM enrollments         UNION ALL
SELECT 'QUIZZES',      COUNT(*) FROM quizzes;
