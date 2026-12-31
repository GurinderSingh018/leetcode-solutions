-- ========================================================
-- 620. Not Boring Movies
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 233 ms (Beats 83%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/not-boring-movies/
-- ========================================================

# Write your MySQL query statement below
SELECT * FROM Cinema where description!='boring' and id%2!=0 order by rating desc