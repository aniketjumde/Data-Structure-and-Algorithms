# Duplicates in Limited Range Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of size **n**, containing elements from the range **1** to **n**, and each element appears at most **twice**, return an array of all the integers that appears twice.

 **Note:** You can return the elements in any order.

 **Examples:** 

```
Input: arr[] = [2, 3, 1, 2, 3]
Output: [2, 3] 
Explanation: 2 and 3 occur more than once in the given array.
``` ```
Input: arr[] = [3, 1, 2] 
Output: []
Explanation: There is no repeating element in the array, so the output is empty.
```

## Solution

**Language:** Java  
**Runtime:** 0.17 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T11:14:47.978Z  

```java
class Solution {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here
        HashSet<Integer> set=new HashSet<>();
        ArrayList<Integer> list=new ArrayList<>();
        
        for(int num:arr)
        {
            if(set.contains(num))
            {
                list.add(num);
            }
            else
            {
                set.add(num);
            }
        }
        
        return list;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-duplicates-in-an-array/1)