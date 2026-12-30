-- ========================================================
-- 1757. Recyclable and Low Fat Products
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 707 ms (Beats 18%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/recyclable-and-low-fat-products/
-- ========================================================

# Write your MySQL query statement below
select product_id from Products where low_fats='Y' and recyclable='Y'