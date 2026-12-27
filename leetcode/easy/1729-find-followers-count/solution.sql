# Write your MySQL query statement below
SELECT user_id,COUNT(*) followers_count FROM Followers GROUP BY user_Id ORDER BY user_Id ASC;