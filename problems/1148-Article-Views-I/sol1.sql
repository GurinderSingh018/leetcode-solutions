-- ========================================================
-- 1148. Article Views I
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 390 ms (Beats 65%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/article-views-i/
-- ========================================================

# Write your MySQL query statement below
SELECT distinct author_id as id FROM Views where author_id=viewer_id order by author_id asc