-- ========================================================
-- 1683. Invalid Tweets
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 628 ms (Beats 40%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/invalid-tweets/
-- ========================================================

# Write your MySQL query statement below
SELECT tweet_id FROM Tweets where LENGTH(content)>15