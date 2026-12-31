-- ========================================================
-- 1378. Replace Employee ID With The Unique Identifier
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #1
-- Runtime    : 1178 ms (Beats 51%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/
-- ========================================================

# Write your MySQL query statement below
select eu.unique_id , e.name from Employees as e left join EmployeeUNI as eu on e.id=eu.id