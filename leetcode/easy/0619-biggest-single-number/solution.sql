# Write your MySQL query statement below

SELECT MAX(num) AS num  FROM MyNumbers WHERE num IN(SELECT * FROM MyNumbers GROUP BY num HAVING count(num)<=1);